package com.example.appap2

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PersonalInfoActivity : AppCompatActivity() {

    private lateinit var nameInput: EditText
    private lateinit var ageInput: EditText
    private lateinit var horizonSpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_personal_info)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.personalInfoRoot)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nameInput = findViewById(R.id.editName)
        ageInput = findViewById(R.id.editAge)
        horizonSpinner = findViewById(R.id.spinnerHorizon)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.horizon_options,
            R.layout.item_spinner_white
        )
        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown_white)
        horizonSpinner.adapter = adapter

        findViewById<Button>(R.id.buttonGoToQuiz).setOnClickListener { goToQuizScreen() }
    }

    private fun goToQuizScreen() {
        val name = nameInput.text.toString().trim()
        val ageText = ageInput.text.toString().trim()
        val horizon = horizonSpinner.selectedItem?.toString().orEmpty()

        if (name.isEmpty()) {
            Toast.makeText(this, R.string.validation_name_required, Toast.LENGTH_SHORT).show()
            return
        }

        if (ageText.isEmpty()) {
            Toast.makeText(this, R.string.validation_age_required, Toast.LENGTH_SHORT).show()
            return
        }

        val age = ageText.toIntOrNull()
        if (age == null || age <= 0) {
            Toast.makeText(this, R.string.validation_age_number, Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(this, QuizActivity::class.java).apply {
            putExtra(IntentKeys.EXTRA_NAME, name)
            putExtra(IntentKeys.EXTRA_AGE, age)
            putExtra(IntentKeys.EXTRA_HORIZON, horizon)
        }
        startActivity(intent)
    }
}
