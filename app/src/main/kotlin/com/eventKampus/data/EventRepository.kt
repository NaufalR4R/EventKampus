package com.eventKampus.data

import com.eventKampus.model.EventItem
import com.eventKampus.R

object EventRepository {

    private val eventList: List<EventItem> = listOf(
        EventItem(
            id = 1,
            namaEvent = "Seminar Nasional AI & Machine Learning",
            penyelenggara = "Himpunan Mahasiswa Teknik Informatika",
            tanggal = "Sabtu, 19 Juli 2025 | 08.00 – 16.00 WIB",
            lokasi = "Auditorium Utama Gedung Rektorat Lt. 3",
            deskripsi = "Seminar nasional bertema kecerdasan buatan dan machine learning ini menghadirkan " +
                    "pembicara-pembicara terkemuka dari industri teknologi dan akademisi. Peserta akan " +
                    "mendapatkan wawasan mendalam mengenai tren terkini AI, aplikasi ML di dunia nyata, " +
                    "serta peluang karier di bidang teknologi. Tersedia sesi tanya jawab interaktif dan " +
                    "networking session bersama para pakar.",
            imageResId = R.drawable.ic_event_seminar,
            kategori = "Seminar"
        ),
        EventItem(
            id = 2,
            namaEvent = "Lomba Desain UI/UX Tingkat Nasional",
            penyelenggara = "Unit Kegiatan Mahasiswa Desain Kreatif",
            tanggal = "Jumat – Minggu, 25–27 Juli 2025",
            lokasi = "Gedung Laboratorium Komputer Lt. 2, Ruang LC-201",
            deskripsi = "Kompetisi desain antarmuka pengguna tingkat nasional yang terbuka bagi mahasiswa " +
                    "dari seluruh universitas di Indonesia. Peserta akan merancang solusi desain aplikasi " +
                    "mobile untuk permasalahan nyata yang diberikan oleh panitia. Pemenang akan mendapatkan " +
                    "hadiah uang tunai, sertifikat bergengsi, serta kesempatan magang di perusahaan sponsor.",
            imageResId = R.drawable.ic_event_lomba,
            kategori = "Lomba"
        ),
        EventItem(
            id = 3,
            namaEvent = "Workshop Android Development Pemula",
            penyelenggara = "Google Developer Student Club (GDSC)",
            tanggal = "Rabu, 30 Juli 2025 | 09.00 – 15.00 WIB",
            lokasi = "Ruang Kelas C-302, Gedung Kuliah Bersama",
            deskripsi = "Workshop hands-on pengembangan aplikasi Android menggunakan Kotlin dan Android Studio. " +
                    "Materi mencakup dasar-dasar pemrograman Android, pengenalan Jetpack Components, " +
                    "arsitektur MVVM, serta cara publish aplikasi ke Google Play Store. Workshop ini " +
                    "sangat cocok untuk mahasiswa yang ingin memulai karier sebagai Android Developer.",
            imageResId = R.drawable.ic_event_workshop,
            kategori = "Workshop"
        ),
        EventItem(
            id = 4,
            namaEvent = "Seminar Kewirausahaan Digital 2025",
            penyelenggara = "Pusat Inkubasi Bisnis Universitas",
            tanggal = "Kamis, 7 Agustus 2025 | 13.00 – 17.00 WIB",
            lokasi = "Aula Serbaguna Gedung Student Center",
            deskripsi = "Seminar yang membahas ekosistem startup digital di Indonesia, strategi membangun " +
                    "produk digital yang sukses, serta cara mendapatkan pendanaan dari investor. " +
                    "Menghadirkan founder startup unicorn dan praktisi bisnis digital berpengalaman. " +
                    "Terbuka untuk seluruh mahasiswa yang tertarik di bidang kewirausahaan dan teknologi.",
            imageResId = R.drawable.ic_event_seminar,
            kategori = "Seminar"
        ),
        EventItem(
            id = 5,
            namaEvent = "Lomba Karya Tulis Ilmiah (LKTI) 2025",
            penyelenggara = "Badan Eksekutif Mahasiswa (BEM) Universitas",
            tanggal = "Senin – Jumat, 11–15 Agustus 2025",
            lokasi = "Pusat Administrasi Universitas, Gedung A Lt. 1",
            deskripsi = "Lomba karya tulis ilmiah tingkat nasional dengan tema 'Inovasi Teknologi untuk " +
                    "Keberlanjutan Lingkungan'. Peserta dapat mengirimkan karya dalam berbagai bidang " +
                    "termasuk teknologi hijau, energi terbarukan, dan solusi smart city. Karya terbaik " +
                    "akan dipublikasikan dalam jurnal ilmiah kampus dan mendapatkan bimbingan dari dosen peneliti.",
            imageResId = R.drawable.ic_event_lomba,
            kategori = "Lomba"
        ),
        EventItem(
            id = 6,
            namaEvent = "Workshop Cybersecurity & Ethical Hacking",
            penyelenggara = "Komunitas Information Security (InfoSec) Kampus",
            tanggal = "Sabtu, 23 Agustus 2025 | 08.30 – 17.00 WIB",
            lokasi = "Lab Jaringan Komputer, Gedung Teknologi Lt. 4",
            deskripsi = "Workshop intensif keamanan siber yang membahas teknik-teknik penetration testing, " +
                    "analisis kerentanan sistem, serta praktik ethical hacking secara legal dan bertanggung jawab. " +
                    "Peserta akan mendapatkan pengalaman langsung menggunakan tools industri standar seperti " +
                    "Kali Linux, Metasploit, dan Wireshark dalam lingkungan lab yang aman.",
            imageResId = R.drawable.ic_event_workshop,
            kategori = "Workshop"
        )
    )

    fun getEvents(): List<EventItem> {
        return eventList
    }

    fun getEventById(id: Int): EventItem? {
        return eventList.find { it.id == id }
    }
}
