package com.example.mobileproguas;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {
    private ListView listViewData;
    private DatabaseHelper db;
    private ArrayList<String> dataList;
    private ArrayList<String> descList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        listViewData = findViewById(R.id.listViewData);
        db = new DatabaseHelper(this);
        dataList = new ArrayList<>();
        descList = new ArrayList<>();

        tampilkanData();

        // Aksi ketika salah satu item list diklik -> Pindah ke DetailActivity bawa data
        listViewData.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(DashboardActivity.this, DetailActivity.class);
            intent.putExtra("JUDUL_DATA", dataList.get(position));
            intent.putExtra("DESKRIPSI_DATA", descList.get(position));
            startActivity(intent);
        });
    }

    private void tampilkanData() {
        Cursor cursor = db.getAllData();

        // Jika data di SQLite masih kosong, input data dummy terlebih dahulu
        if (cursor.getCount() == 0) {
            db.insertData("Modul 1: Pengenalan Android", "Membahas arsitektur dasar platform Android Native.");
            db.insertData("Modul 2: Struktur SQLite", "Penyimpanan database relasional lokal menggunakan SQLite Open Helper.");
            db.insertData("Modul 3: Arsitektur Intent", "Mekanisme perpindahan halaman dan transfer data antar Activity.");
            cursor = db.getAllData();
        }

        if (cursor.moveToFirst()) {
            do {
                // Ambil data berdasarkan indeks kolom tabel
                dataList.add(cursor.getString(1)); // Kolom Title
                descList.add(cursor.getString(2)); // Kolom Description
            } while (cursor.moveToNext());
        }
        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        listViewData.setAdapter(adapter);
    }
}