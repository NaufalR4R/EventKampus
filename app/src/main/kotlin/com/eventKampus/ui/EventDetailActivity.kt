package com.eventKampus.ui

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.eventKampus.data.EventRepository
import com.eventKampus.R

class EventDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_detail)

        // Ambil ID dari Intent Extras (bukan objek Parcelable/Serializable)
        val eventId = intent.getIntExtra(EventListActivity.EXTRA_EVENT_ID, -1)

        // Ambil data lengkap dari Repository berdasarkan ID
        val event = EventRepository.getEventById(eventId)

        if (event == null) {
            Toast.makeText(this, "Event tidak ditemukan.", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Bind data ke View
        val imgEvent        = findViewById<ImageView>(R.id.imgEventDetail)
        val tvKategori      = findViewById<TextView>(R.id.tvDetailKategori)
        val tvNamaEvent     = findViewById<TextView>(R.id.tvDetailNamaEvent)
        val tvPenyelenggara = findViewById<TextView>(R.id.tvDetailPenyelenggara)
        val tvTanggal       = findViewById<TextView>(R.id.tvDetailTanggal)
        val tvLokasi        = findViewById<TextView>(R.id.tvDetailLokasi)
        val tvDeskripsi     = findViewById<TextView>(R.id.tvDetailDeskripsi)
        val btnDaftar       = findViewById<Button>(R.id.btnDaftarEvent)

        imgEvent.setImageResource(event.imageResId)
        tvKategori.text = event.kategori
        tvNamaEvent.text = event.namaEvent
        tvPenyelenggara.text = "Diselenggarakan oleh: ${event.penyelenggara}"
        tvTanggal.text = event.tanggal
        tvLokasi.text = event.lokasi
        tvDeskripsi.text = event.deskripsi

        // Warna badge kategori
        val badgeColor = when (event.kategori) {
            "Seminar"  -> getColor(R.color.badge_seminar)
            "Lomba"    -> getColor(R.color.badge_lomba)
            "Workshop" -> getColor(R.color.badge_workshop)
            else       -> getColor(R.color.badge_default)
        }
        tvKategori.backgroundTintList =
            android.content.res.ColorStateList.valueOf(badgeColor)

        // Tombol Daftar Event → tampilkan Toast konfirmasi
        btnDaftar.setOnClickListener {
            Toast.makeText(
                this,
                "✓ Anda telah mendaftar ke \"${event.namaEvent}\"!",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
