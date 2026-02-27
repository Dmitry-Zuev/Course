package com.example.course;


import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.File;

public class DetailActivity extends AppCompatActivity {

    private TextView address, contact;
    private ImageView image;
    private FloatingActionButton fabDelete;
    private int listingId;
    private AppDatabase database;
    private Listing currentListing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        address = findViewById(R.id.detail_address);
        contact = findViewById(R.id.detail_contact);
        image = findViewById(R.id.detail_image);
        fabDelete = findViewById(R.id.fab_delete);
        database = AppDatabase.getInstance(this);

        listingId = getIntent().getIntExtra("listing_id", -1);
        if (listingId == -1) {
            Toast.makeText(this, "Ошибка", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadListing();

        fabDelete.setOnClickListener(v -> showDeleteConfirmationDialog());
    }

    private void loadListing() {
        new Thread(() -> {
            currentListing = database.listingDao().getListingById(listingId);
            runOnUiThread(() -> {
                if (currentListing != null) {
                    address.setText(currentListing.getFullAddress());
                    contact.setText("Контакт: " + currentListing.getContact());
                    File imgFile = new File(currentListing.getPhotoPath());
                    if (imgFile.exists()) {
                        Glide.with(this).load(imgFile).into(image);
                    } else {
                        image.setImageResource(android.R.color.darker_gray);
                    }
                } else {
                    Toast.makeText(this, "Объявление не найдено", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }).start();
    }

    private void showDeleteConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Удаление объявления")
                .setMessage("Вы уверены, что хотите удалить это объявление?")
                .setPositiveButton("Удалить", (dialog, which) -> deleteListing())
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void deleteListing() {
        new Thread(() -> {
            if (currentListing != null) {
                File imgFile = new File(currentListing.getPhotoPath());
                if (imgFile.exists()) {
                    imgFile.delete();
                }
                database.listingDao().delete(currentListing);
            }
            runOnUiThread(() -> {
                Toast.makeText(this, "Объявление удалено", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }
}