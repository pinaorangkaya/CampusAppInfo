package com.pina.campusinfoapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {

    private val _announcements = MutableLiveData<List<Announcement>>()
    val announcements: LiveData<List<Announcement>> = _announcements

    private val _userName = MutableLiveData<String>()
    val userName: LiveData<String> = _userName

    init {
        loadAnnouncements()
        _userName.value = "PINA CANTIQ IMOET"
    }

    private fun loadAnnouncements() {
        val data = listOf(
            Announcement(1, "Seminar Nasional Teknologi", "Seminar ini akan membahas tren AI terbaru.", "20 Okt 2023", "Akademik"),
            Announcement(2, "Lomba Esai Mahasiswa", "Tunjukkan bakat menulismu di tingkat nasional.", "22 Okt 2023", "Kompetisi"),
            Announcement(3, "Beasiswa Luar Negeri", "Pendaftaran beasiswa Erasmus+ telah dibuka.", "25 Okt 2023", "Beasiswa"),
            Announcement(4, "Workshop Android Development", "Belajar membuat aplikasi Android dari nol.", "28 Okt 2023", "Workshop"),
            Announcement(5, "Pekan Olahraga Kampus", "Mari bergabung dan berkompetisi secara sehat.", "1 Nov 2023", "Olahraga")
        )
        _announcements.value = data
    }
}
