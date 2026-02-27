package com.example.course;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnSearch, btnCreate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSearch = findViewById(R.id.btn_search);
        btnCreate = findViewById(R.id.btn_create);

        btnSearch.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ListingsActivity.class))
        );

        btnCreate.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CreateListingActivity.class))
        );
    }
}