package com.example.aplikasicatatantugaskuliah;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailData extends AppCompatActivity {

    private TextView tvJudul, tvMatkul, tvDeadline, tvDeskripsi, tvStatus;
    private Button btnKembali;
    private final String TAG = "Lifecycle_Ikram_Detail";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_data);
        Log.d(TAG, "onCreate: Menampilkan Detail");

        tvJudul = findViewById(R.id.tv_detail_judul);
        tvMatkul = findViewById(R.id.tv_detail_matkul);
        tvDeadline = findViewById(R.id.tv_detail_deadline);
        tvDeskripsi = findViewById(R.id.tv_detail_deskripsi);
        tvStatus = findViewById(R.id.tv_detail_status);
        btnKembali = findViewById(R.id.btn_kembali);

        TugasKuliah dataTugas = (TugasKuliah) getIntent().getSerializableExtra("DATA_TUGAS");

        if (dataTugas != null) {
            tvJudul.setText(dataTugas.getJudulTugas());
            tvMatkul.setText("Mata Kuliah: " + dataTugas.getMataKuliah());
            tvDeadline.setText("Deadline: " + dataTugas.getDeadline());
            tvDeskripsi.setText(dataTugas.getDeskripsi());

            String status = dataTugas.isStatusSelesai() ? "Status: SUDAH SELESAI" : "Status: BELUM SELESAI";
            tvStatus.setText(status);
        } else {
            Toast.makeText(this, "Data tidak ditemukan", Toast.LENGTH_SHORT).show();
        }

        btnKembali.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Keluar dari Detail");
        Toast.makeText(getApplicationContext(), "Keluar dari Detail (onDestroy)", Toast.LENGTH_SHORT).show();
    }
}