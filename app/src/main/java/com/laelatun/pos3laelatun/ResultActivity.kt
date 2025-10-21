package com.laelatun.pos3laelatun

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.laelatun.pos3laelatun.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvFullName.text = intent.getStringExtra("FULL_NAME")
        binding.tvUsername.text = intent.getStringExtra("USERNAME")
        binding.tvEmail.text = intent.getStringExtra("EMAIL")
        binding.tvAge.text = intent.getStringExtra("AGE")
        binding.tvGender.text = intent.getStringExtra("GENDER")
    }
}
