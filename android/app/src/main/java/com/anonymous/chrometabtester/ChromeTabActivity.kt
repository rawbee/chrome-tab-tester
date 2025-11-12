package com.anonymous.chrometabtester

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent

class ChromeTabActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create a simple button programmatically
        val button = Button(this).apply {
            text = "Open Chrome Tab"
            textSize = 18f
            setPadding(50, 50, 50, 50)
            setOnClickListener {
                launchChromeCustomTab()
            }
        }

        setContentView(button)
    }

    private fun launchChromeCustomTab() {
        val url = "https://chase.com"
        val builder = CustomTabsIntent.Builder()
        val customTabsIntent = builder.build()
        customTabsIntent.launchUrl(this, Uri.parse(url))
    }
}
