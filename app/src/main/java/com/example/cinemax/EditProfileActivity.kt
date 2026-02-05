package com.example.cinemax

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val pref = getSharedPreferences("user_pref", MODE_PRIVATE)

        // load data lama
        etName.setText(pref.getString("name", "Ferdiansah"))
        etEmail.setText(pref.getString("email", "ferdi@email.com"))

        btnSave.setOnClickListener {
            pref.edit()
                .putString("name", etName.text.toString())
                .putString("email", etEmail.text.toString())
                .apply()

            Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
