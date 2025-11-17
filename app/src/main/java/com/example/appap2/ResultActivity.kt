package com.example.appap2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.resultRoot)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val profileLabelRes = intent.getIntExtra(
            IntentKeys.EXTRA_PROFILE_LABEL_RES,
            R.string.profile_moderate_title
        )
        val profileDescriptionRes = intent.getIntExtra(
            IntentKeys.EXTRA_PROFILE_DESCRIPTION_RES,
            R.string.profile_moderate_description
        )
        val shareText =
            intent.getStringExtra(IntentKeys.EXTRA_SHARE_TEXT)
                ?: getString(R.string.share_fallback_message)

        findViewById<TextView>(R.id.textProfileTitle).text = getString(profileLabelRes)
        findViewById<TextView>(R.id.textProfileDescription).text =
            getString(profileDescriptionRes)

        findViewById<Button>(R.id.buttonShareProfile).setOnClickListener {
            shareProfile(shareText)
        }
    }

    private fun shareProfile(message: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, message)
        }
        startActivity(Intent.createChooser(sendIntent, getString(R.string.share_chooser_title)))
    }
}
