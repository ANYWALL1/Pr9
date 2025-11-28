package com.example.pr9

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.fragment.app.FragmentActivity

class AlbumsActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_albums)

        val album1 = findViewById<ImageView>(R.id.imgAlbum1)
        album1.setOnClickListener {
            startActivity(Intent(this, SongListActivity::class.java))
        }
    }
}
