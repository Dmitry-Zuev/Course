package com.example.course;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import java.util.List;

public class ListingsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ListingsAdapter adapter;
    private ProgressBar progressBar;
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listings);

        recyclerView = findViewById(R.id.recycler_view);
        progressBar = findViewById(R.id.progress_bar);
        database = AppDatabase.getInstance(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadListings();
    }

    private void loadListings() {
        progressBar.setVisibility(View.VISIBLE);
        String currentUserId = UserManager.getCurrentUserId(this);

        new Thread(() -> {
            List<Listing> listings = database.listingDao().getListingsForUser(currentUserId);
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                adapter = new ListingsAdapter(listings, listing -> {
                    Intent intent = new Intent(ListingsActivity.this, DetailActivity.class);
                    intent.putExtra("listing_id", listing.getId());
                    startActivity(intent);
                });
                recyclerView.setAdapter(adapter);
            });
        }).start();
    }
    @Override
    protected void onResume() {
        super.onResume();
        loadListings(); // перезагружаем список при возврате на экран
    }
}