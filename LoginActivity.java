package com.example.mobileproguas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private Button btnMasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Menyambungkan komponen Java dengan ID yang ada di XML
        btnMasuk = findViewById(R.id.btnMasuk);

        // Fungsi klik tombol untuk pindah ke halaman DashboardActivity
        btnMasuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                // Fungsi klik tombol untuk pindah ke halaman DashboardActivity
                btnMasuk.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                        startActivity(intent);

                        // Tambahkan baris ini agar halaman Login dihancurkan dari riwayat
                        finish();
                    }
                });
            }
        });
    }
}