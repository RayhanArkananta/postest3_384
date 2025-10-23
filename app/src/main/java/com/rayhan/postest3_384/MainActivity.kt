package com.rayhan.postest3_384

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.rayhan.postest3_384.HasilActivity.Companion.EXTRA_EMAIL
import com.rayhan.postest3_384.HasilActivity.Companion.EXTRA_JK
import com.rayhan.postest3_384.HasilActivity.Companion.EXTRA_NAMA
import com.rayhan.postest3_384.HasilActivity.Companion.EXTRA_UMUR
import com.rayhan.postest3_384.HasilActivity.Companion.EXTRA_USERNAME
import com.rayhan.postest3_384.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val username = binding.etUsername.text.toString().trim()
            val umur = binding.etUmur.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val konfirmasiPassword = binding.etConfirmPassword.text.toString().trim()

            if (nama.isEmpty() || username.isEmpty() || umur.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Harap isi semua data terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!password.matches(Regex("\\d+"))) {
                binding.etPassword.error = "Password hanya boleh berisi angka"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                binding.etPassword.error = "Isi Password terlebih dahulu"
                return@setOnClickListener
            }

            if (konfirmasiPassword.isEmpty()) {
                binding.etConfirmPassword.error = "Konfirmasi password harus diisi"
                return@setOnClickListener
            }

            if (password != konfirmasiPassword) {
                binding.etConfirmPassword.error = "Konfirmasi ulang password"
                Toast.makeText(this, "Konfirmasi password tidak sama", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedJkId = binding.rgJk.checkedRadioButtonId
            if (selectedJkId == -1) {
                Toast.makeText(this, "Silakan pilih jenis kelamin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val jk = when (selectedJkId) {
                binding.rbMale.id -> "Laki-laki"
                binding.rbFemale.id -> "Perempuan"
                else -> ""
            }

            val intent = Intent(this, HasilActivity::class.java).apply {
                putExtra(EXTRA_NAMA, nama)
                putExtra(EXTRA_USERNAME, username)
                putExtra(EXTRA_UMUR, umur)
                putExtra(EXTRA_EMAIL, email)
                putExtra(EXTRA_JK, jk)
            }
            startActivity(intent)
        }
    }
}
