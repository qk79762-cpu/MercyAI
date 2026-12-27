package com.mercyai.app

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 40, 40, 40)

        val title = TextView(this)
        title.text = "MercyAI"
        title.textSize = 28f
        layout.addView(title)

        val chat = TextView(this)
        chat.text = "\nAssalam o Alaikum! Main MercyAI hun. Kuch likho, main jawab dunga.\n"
        chat.textSize = 18f

        val scroll = ScrollView(this)
        scroll.addView(chat)
        layout.addView(scroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))

        val input = EditText(this)
        input.hint = "Yahan likho..."
        layout.addView(input)

        val button = Button(this)
        button.text = "Bhejo"
        layout.addView(button)

        button.setOnClickListener {
            val msg = input.text.toString().trim()
            if (msg.isNotEmpty()) {
                val reply= "salam main mercyAI Hoon"
 chat.append("\nTum: $msg\nMercyAI: $reply\n")
                input.setText("")
                scroll.post { scroll.fullScroll(ScrollView.FOCUS_DOWN) }
            }
        }

        setContentView(layout)
    }
}
