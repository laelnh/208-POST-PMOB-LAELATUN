package com.laelatun.pos3laelatun

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.ActionMode
import android.view.MotionEvent
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import com.laelatun.pos3laelatun.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Nonaktifkan keyboard otomatis muncul
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val editTexts = listOf(
            binding.etFullName,
            binding.etUsername,
            binding.etEmail,
            binding.etAge,
            binding.etPassword,
            binding.etConfirmPassword
        )

        editTexts.forEach { et ->
            // ✅ Cegah keyboard muncul
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                et.showSoftInputOnFocus = false
            } else {
                try {
                    val method = android.widget.EditText::class.java.getMethod(
                        "setShowSoftInputOnFocus",
                        Boolean::class.javaPrimitiveType
                    )
                    method.invoke(et, false)
                } catch (_: Exception) {}
            }

            // ✅ Cegah seleksi & long click
            et.isLongClickable = false
            et.setTextIsSelectable(false)
            et.customSelectionActionModeCallback = object : ActionMode.Callback {
                override fun onCreateActionMode(mode: ActionMode?, menu: android.view.Menu?) = false
                override fun onPrepareActionMode(mode: ActionMode?, menu: android.view.Menu?) = false
                override fun onActionItemClicked(mode: ActionMode?, item: android.view.MenuItem?) = false
                override fun onDestroyActionMode(mode: ActionMode?) {}
            }



        }

        // Tombol submit
        binding.btnSubmit.setOnClickListener {
            val fullName = binding.etFullName.text.toString()
            val username = binding.etUsername.text.toString()
            val email = binding.etEmail.text.toString()
            val age = binding.etAge.text.toString()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()
            val gender = if (binding.rbMale.isChecked) "Laki-laki" else "Perempuan"

            if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() ||
                age.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()
            ) {
                android.widget.Toast.makeText(
                    this,
                    "Semua field harus diisi!",
                    android.widget.Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                android.widget.Toast.makeText(
                    this,
                    "Password tidak cocok!",
                    android.widget.Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("FULL_NAME", fullName)
                putExtra("USERNAME", username)
                putExtra("EMAIL", email)
                putExtra("AGE", age)
                putExtra("GENDER", gender)
            }
            startActivity(intent)
        }
    }
}
