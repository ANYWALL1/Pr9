package com.example.pr9

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.fragment.app.FragmentActivity

class SongListActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_song_list)

        val song1 = findViewById<LinearLayout>(R.id.layoutSong1)
        song1.setOnClickListener {
            startActivity(Intent(this, PlayerActivity::class.java))
        }
    }
}
