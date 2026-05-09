package com.example.kocaelisporapp

import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class ChantsFragment : Fragment(R.layout.fragment_chants) {

    private var mediaPlayer: MediaPlayer? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cardBeste1 = view.findViewById<CardView>(R.id.card_beste1)
        val cardBeste2 = view.findViewById<CardView>(R.id.card_beste2)
        val cardBeste3 = view.findViewById<CardView>(R.id.card_beste3)
        val tvNowPlaying = view.findViewById<TextView>(R.id.tv_now_playing)
        val btnStopMusic = view.findViewById<Button>(R.id.btn_stop_music)

        cardBeste1.setOnClickListener {
            playMusic(R.raw.beste1)
            tvNowPlaying.text = "Şu an çalan: Körfezim Bak İşte"
            btnStopMusic.visibility = View.VISIBLE
        }

        cardBeste2.setOnClickListener {
            playMusic(R.raw.beste2)
            tvNowPlaying.text = "Şu an çalan: Basra Değil İzmit Körfezi"
            btnStopMusic.visibility = View.VISIBLE
        }

        cardBeste3.setOnClickListener {
            playMusic(R.raw.beste3)
            tvNowPlaying.text = "Şu an çalan: Yeşili Var Siyahı Var"
            btnStopMusic.visibility = View.VISIBLE
        }

        btnStopMusic.setOnClickListener {
            stopMusic()
            tvNowPlaying.text = "Şu an çalan: Yok"
            btnStopMusic.visibility = View.GONE
        }
    }

    private fun playMusic(songId: Int) {
        stopMusic() // Önceki şarkıyı susturur
        mediaPlayer = MediaPlayer.create(requireContext(), songId)
        mediaPlayer?.start()

        // Müzik kendiliğinden bittiğinde butonu tekrar gizle
        mediaPlayer?.setOnCompletionListener {
            view?.findViewById<TextView>(R.id.tv_now_playing)?.text = "Şu an çalan: Yok"
            view?.findViewById<Button>(R.id.btn_stop_music)?.visibility = View.GONE
        }
    }

    private fun stopMusic() {
        if (mediaPlayer?.isPlaying == true) {
            mediaPlayer?.stop()
        }
        mediaPlayer?.release()
        mediaPlayer = null
    }

    override fun onPause() {
        super.onPause()
        stopMusic() // Kullanıcı Ana Sayfaya veya başka sekmeye geçerse müziği kapat
    }
}