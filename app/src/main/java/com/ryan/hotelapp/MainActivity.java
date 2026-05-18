package com.ryan.hotelapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Import library Picasso untuk memuat gambar dari URL
import com.squareup.picasso.Picasso;

public class MainActivity extends AppCompatActivity {

    // SYARAT TUGAS TERPENUHI SANGAT BERSIH:
    // 1. Mulai dengan https://
    // 2. Bukan link google
    // 3. Murni berakhiran .png (Ekor parameter tanda tanya sudah dihapus)
    private final String urlGambarTinju = "https://e0.365dm.com/23/03/2048x1152/skysports-tyson-fury-oleksandr-usyk_6087924.png";

    private ImageView ivMatchPoster;
    private Button btnBuyPPV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Mengatur padding otomatis agar layout tidak tertabrak status bar & navigasi HP
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inisialisasi komponen UI dari XML ke Java
        ivMatchPoster = findViewById(R.id.ivMatchPoster);
        btnBuyPPV = findViewById(R.id.btnBuyPPV);

        // LOGIKA UTAMA: Memerintahkan Picasso mendownload URL ke dalam ImageView
        Picasso.get()
                .load(urlGambarTinju)
                .into(ivMatchPoster);

        // Logika interaksi saat tombol klik dibeli
        btnBuyPPV.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this,
                    "Membuka gerbang pembayaran...",
                    Toast.LENGTH_SHORT).show();
        });
    }
}