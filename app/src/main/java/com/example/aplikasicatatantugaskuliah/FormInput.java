package com.example.aplikasicatatantugaskuliah;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FormInput extends AppCompatActivity {

    private EditText etJudul, etMatkul, etDeadline, etDeskripsi;
    private Switch swStatus;
    private Button btnSimpan, btnBatal;
    private final String TAG = "Lifecycle_Ikram";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_input);

        etJudul = findViewById(R.id.et_judul);
        etMatkul = findViewById(R.id.et_matkul);
        etDeadline = findViewById(R.id.et_deadline);
        etDeskripsi = findViewById(R.id.et_deskripsi);
        swStatus = findViewById(R.id.sw_status);
        btnSimpan = findViewById(R.id.btn_simpan);
        btnBatal = findViewById(R.id.btn_toast);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBatal.setOnClickListener(v -> {
            Toast.makeText(this, "Input dibatalkan", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnSimpan.setOnClickListener(v -> {
            String judul = etJudul.getText().toString().trim();
            String matkul = etMatkul.getText().toString().trim();
            String deadline = etDeadline.getText().toString().trim();
            String deskripsi = etDeskripsi.getText().toString().trim();
            boolean isSelesai = swStatus.isChecked();

            if (judul.isEmpty() || matkul.isEmpty()) {
                Toast.makeText(this, "Harap isi Judul dan Mata Kuliah!", Toast.LENGTH_SHORT).show();
            } else {
                TugasKuliah tugasBaru = new TugasKuliah(judul, matkul, deskripsi, deadline, isSelesai);

                try {
                    // Inisialisasi Database dengan URL
                    FirebaseDatabase database = FirebaseDatabase.getInstance("https://aplikasicatatantugaskuli-72c33-default-rtdb.firebaseio.com/");
                    DatabaseReference myRef = database.getReference("daftar_tugas");

                    // Supaya data tetap sinkron meski internet naik-turun
                    myRef.keepSynced(true);

                    // PROSES SIMPAN (Dijalankan di background)
                    myRef.push().setValue(tugasBaru);

                    // LANGSUNG PINDAH HALAMAN (Agar tidak stuck menanti respon server)
                    Toast.makeText(FormInput.this, "Data Sedang Dikirim...", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(FormInput.this, DetailData.class);
                    intent.putExtra("DATA_TUGAS", tugasBaru);
                    startActivity(intent);
                    finish();

                } catch (Exception e) {
                    Log.e("FIREBASE_ERROR", "Gagal koneksi: " + e.getMessage());
                    // Tetap pindah halaman sebagai backup
                    Intent intent = new Intent(FormInput.this, DetailData.class);
                    intent.putExtra("DATA_TUGAS", tugasBaru);
                    startActivity(intent);
                }
            }
        });
    }

    // --- Lifecycle Methods ---
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Muncul");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Interaksi");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Dijeda");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Berhenti");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Hancur");
        Toast.makeText(getApplicationContext(), "Activity Destroyed", Toast.LENGTH_SHORT).show();
    }
}