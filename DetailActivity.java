package com.example.mobileproguas;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    private TextView tvDetailTitle, tvDetailDesc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailDesc = findViewById(R.id.tvDetailDesc);

        // Menangkap data yang dikirim dari DashboardActivity
        String judul = getIntent().getStringExtra("JUDUL_DATA");
        String deskripsi = getIntent().getStringExtra("DESKRIPSI_DATA");

        // Set teks ke komponen UI
        if (judul != null) tvDetailTitle.setText(judul);
        if (deskripsi != null) tvDetailDesc.setText(deskripsi);
    }
}