package com.tugas.translateengtoidn

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.tugas.translateengtoidn.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi
        val etInput = findViewById<EditText>(R.id.etInput)
        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        // Daftar Kata 30
        val kamusData = mapOf(
            "achieve" to "meraih",
            "active" to "aktif",
            "beautiful" to "indah",
            "believe" to "percaya",
            "brave" to "berani",
            "bright" to "terang",
            "careful" to "hati-hati",
            "challenge" to "tantangan",
            "danger" to "bahaya",
            "decision" to "keputusan",
            "dream" to "mimpi",
            "enough" to "cukup",
            "experience" to "pengalaman",
            "famous" to "terkenal",
            "freedom" to "kebebasan",
            "gentle" to "lembut",
            "happy" to "bahagia",
            "honest" to "jujur",
            "imagine" to "membayangkan",
            "journey" to "perjalanan",
            "kind" to "baik hati",
            "knowledge" to "pengetahuan",
            "learn" to "belajar",
            "lucky" to "beruntung",
            "mountain" to "gunung",
            "nature" to "alam",
            "ocean" to "samudra",
            "patient" to "sabar",
            "quiet" to "tenang",
            "responsible" to "bertanggung jawab",
            "strong" to "kuat",
            "success" to "berhasil",
            "together" to "bersama",
            "understand" to "mengerti",
            "victory" to "kemenangan",
            "wonderful" to "luar biasa",
            "young" to "muda"
        )

        // 3. Logika Tombol Klik
        btnCheck.setOnClickListener {
            val kataKunci = etInput.text.toString().lowercase().trim()

            if (kataKunci.isEmpty()) {
                tvHasil.text = "Silahkan masukkan kata!"
            } else {
                // Cek apakah kata ada di dalam daftar kamusData
                val hasil = kamusData[kataKunci]

                if (hasil != null) {
                    // Jika ditemukan
                    tvHasil.text = "Arti: $hasil"
                } else {
                    // Jika tidak ditemukan
                    tvHasil.text = "Maaf, kata tidak ditemukan"
                }
            }
        }
    }
}