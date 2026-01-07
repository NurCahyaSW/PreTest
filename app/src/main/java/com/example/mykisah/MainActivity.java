package com.example.mykisah;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int likePantai = 0, likeTahunBaru = 0, likeUmbul = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Like Text
        TextView like1 = findViewById(R.id.likePantai);
        TextView like2 = findViewById(R.id.likeTahunBaru);
        TextView like3 = findViewById(R.id.likeUmbul);

        // Like Button
        ImageView btnLike1 = findViewById(R.id.btnLikePantai);
        ImageView btnLike2 = findViewById(R.id.btnLikeTahunBaru);
        ImageView btnLike3 = findViewById(R.id.btnLikeUmbul);

        // Detail Click
        findViewById(R.id.cardPantai).setOnClickListener(v ->
                openDetail(
                        "Pantai",
                        R.drawable.pantai,
                        "Pada tanggal 23 Desember 2025 jam 3 pagi saya berangkat bersama teman-teman saya sebanyak 7 orang menuju ke Pantai Watunene dengan naik motor. Rasanya sangat menyenangkan karena sepanjang perjalanan sepi, tidak banyak kendaraan lain yang lewat, dan lampu lalu lintas pun hanya warna kuning yang hidup, menandakan hati-hati. Kami melaju secepat mungkin supaya dapat segera sampai dan dapat melihat sunrise di pantai. Akhirnya kami tiba sekitar jam setengah 6 pagi, dan kami melihat sunrise saat di jalan. Setelah sampai, kami bermain di pantai dan berfoto-foto, serta masak mie dan minum kopi, lalu tidur sebentar di warung yang sudah dipersilahkan penjualnya. Siang harinya, kami pindah ke pantai Watulawang, kami masak dan makan ayam di sana, lalu bermain di pantai lagi, hingga sore kami semua mandi. Lalu lami lanjut lagi ke pantai selanjutnya, yaitu pantai Trenggole untuk berfoto-foto, membuat konten video, dan melihat sunset. Setelah sunset, kami langsung pulang, di jalan sangat gelap sekali, tidak ada lampu jalan, dan lampu motor kami pun tidak terlalu terang, padahal saat itu masih sekitar jam setengah 7 malam. Higga akhirnya kami tiba di rumah kami masing-masing jam 9 malam."
                )
        );

        findViewById(R.id.cardTahunBaru).setOnClickListener(v ->
                openDetail(
                        "Malam Tahun Baru",
                        R.drawable.tahun_baru,
                        "Pada malam pergantian tahun 2025 ke tahun baru 2026, saya dan keluarga besar saya berkumpul bersama di rumah saudara saya yang ada di Boyolali, dan kami membakar berbagai macam makanan, seperti frozen food, sosis, sate ayam, sate taichan, tahu bakso, sate kenyil, dan lainnya. Beberapa dari kami ada yang memakannya langsung setelah selesai dibakar dan ada juga yang memakannya dengan nasi sebagai lauk. Lalu kami tidur sekitar jam 2 pagi hingga bangun jam 6 pagi, dan kami pergi ke Waduk Cengklik Boyolali. Setelah itu kami sarapan bersama dengan lauk rica menthok dan menthok goreng. Lalu kami bersantai bersama, saling mengobrol, dan akhirnya kami pulang sekitar jam 3 sore, saat hujan."
                )
        );

        findViewById(R.id.cardUmbul).setOnClickListener(v ->
                openDetail(
                        "Berenang di Umbul",
                        R.drawable.umbul,
                        "Pada tanggal 2 Januari 2026, saya dan saudara saya pergi berenang di Umbul Sigedhang dan Umbul Kapilaler. Kami berangkat sekitar jam 10 pagi hingga sampai sana jam setengah 12 siang. Selama perjalanan cuaca panas, tetapi setelah sampai di sana, langit mendung, cuaca menjadi sejuk, dan membuat hawanya semakin dingin saat saya berenang bersama saudara saya dan banyak ikan di sana. Lalu kami pulang sekitar jam 2 siang, mampir makan mie ayam yang sangat enak di daerah desa di dekat umbul tersebut. Lalu kami lanjut pergi ke rumah saudara kami yang ada di Karanganyar, kami bersantai di sana dan bermain PS. Rasanya seperti nostalgia saat kami kecil dulu yang sangat suka bermain PS."
                )
        );

        // Like Action
        btnLike1.setOnClickListener(v -> {
            likePantai++;
            like1.setText(likePantai + " Like");
        });

        btnLike2.setOnClickListener(v -> {
            likeTahunBaru++;
            like2.setText(likeTahunBaru + " Like");
        });

        btnLike3.setOnClickListener(v -> {
            likeUmbul++;
            like3.setText(likeUmbul + " Like");
        });
    }

    void openDetail(String title, int image, String story) {
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("title", title);
        intent.putExtra("image", image);
        intent.putExtra("story", story);
        startActivity(intent);
    }
}
