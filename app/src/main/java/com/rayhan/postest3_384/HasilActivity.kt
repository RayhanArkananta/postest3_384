package com.rayhan.postest3_384

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rayhan.postest3_384.databinding.ActivityHasilBinding

class HasilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHasilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra(EXTRA_NAMA)
        val username = intent.getStringExtra(EXTRA_USERNAME)
        val umur = intent.getStringExtra(EXTRA_UMUR)
        val email = intent.getStringExtra(EXTRA_EMAIL)
        val jk = intent.getStringExtra(EXTRA_JK)

        binding.apply {
            tvNama.text = "$nama"
            tvUsername.text = "$username"
            tvUmur.text = "$umur"
            tvEmail.text = "$email"
            tvJk.text = "$jk"
        }
    }

    companion object {
        const val EXTRA_NAMA = "nama"
        const val EXTRA_USERNAME = "username"
        const val EXTRA_UMUR = "umur"
        const val EXTRA_EMAIL = "email"
        const val EXTRA_JK = "Jenis_kelamin"
    }
}