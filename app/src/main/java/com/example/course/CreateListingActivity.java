package com.example.course;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;

public class CreateListingActivity extends AppCompatActivity {

    private TextInputEditText etCountry, etCity, etStreet, etHouse, etContact;
    private ImageView ivPhoto;
    private Button btnSelectPhoto, btnSave;
    private ProgressBar progressBar;
    private AppDatabase database;

    private Uri selectedImageUri;
    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    ivPhoto.setImageURI(selectedImageUri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_listing);

        database = AppDatabase.getInstance(this);

        etCountry = findViewById(R.id.et_country);
        etCity = findViewById(R.id.et_city);
        etStreet = findViewById(R.id.et_street);
        etHouse = findViewById(R.id.et_house);
        etContact = findViewById(R.id.et_contact);
        ivPhoto = findViewById(R.id.iv_photo);
        btnSelectPhoto = findViewById(R.id.btn_select_photo);
        btnSave = findViewById(R.id.btn_save);
        progressBar = findViewById(R.id.progress_bar);

        btnSelectPhoto.setOnClickListener(v -> openImagePicker());
        btnSave.setOnClickListener(v -> saveListing());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        imagePickerLauncher.launch(intent);
    }

    private void saveListing() {
        String country = etCountry.getText().toString().trim();
        String city = etCity.getText().toString().trim();
        String street = etStreet.getText().toString().trim();
        String house = etHouse.getText().toString().trim();
        String contact = etContact.getText().toString().trim();

        if (country.isEmpty() || city.isEmpty() || street.isEmpty() || house.isEmpty()) {
            Toast.makeText(this, "Заполните все поля адреса", Toast.LENGTH_SHORT).show();
            return;
        }

        if (contact.isEmpty()) {
            Toast.makeText(this, "Введите контактные данные", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedImageUri == null) {
            Toast.makeText(this, "Выберите фото", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        saveImageLocallyAndCreateListing(country, city, street, house, contact);
    }

    private void saveImageLocallyAndCreateListing(String country, String city, String street, String house, String contact) {
        try {
            String fileName = "listing_" + UUID.randomUUID().toString() + ".jpg";
            File outputDir = getFilesDir();
            File outputFile = new File(outputDir, fileName);

            InputStream inputStream = getContentResolver().openInputStream(selectedImageUri);
            FileOutputStream outputStream = new FileOutputStream(outputFile);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.close();
            inputStream.close();

            String userId = UserManager.getCurrentUserId(this);
            Listing listing = new Listing(userId, country, city, street, house, outputFile.getAbsolutePath(), contact);

            new Thread(() -> {
                database.listingDao().insert(listing);
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(CreateListingActivity.this, "Объявление создано!", Toast.LENGTH_SHORT).show();
                    finish();
                });
            }).start();

        } catch (Exception e) {
            progressBar.setVisibility(View.GONE);
            Toast.makeText(this, "Ошибка сохранения фото: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}