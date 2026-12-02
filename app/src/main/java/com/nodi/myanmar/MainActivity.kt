
package com.nodi.myanmar

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 60, 40, 40)

        val title = TextView(this)
        title.text = "Nodi Myanmar"
        title.textSize = 28f
        layout.addView(title)

        val info = TextView(this)
        info.text = "Notification များကို မြန်မာလို အသံထွက်ဖတ်ပေးမည်။"
        info.textSize = 18f
        layout.addView(info)

        val button = Button(this)
        button.text = "Notification Access ဖွင့်ရန်"

        button.setOnClickListener {
            startActivity(
                Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)
            )
        }

        layout.addView(button)
        setContentView(layout)
    }
}
