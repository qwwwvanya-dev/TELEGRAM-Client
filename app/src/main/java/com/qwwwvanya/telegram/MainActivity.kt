package com.qwwwvanya.telegram

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val bg = Color.rgb(7, 11, 20)
    private val panel = Color.rgb(17, 26, 43)
    private val blue = Color.rgb(56, 189, 248)
    private val white = Color.WHITE
    private val muted = Color.rgb(145, 160, 185)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(18), dp(16), dp(18), dp(8))
        }

        root.addView(header())

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(sectionTitle("Твои сообщения"))
        content.addView(searchBox())
        content.addView(sectionTitle("Недавние чаты"))

        content.addView(chatItem("NC", "Nova City", "Добро пожаловать!", "12:45"))
        content.addView(chatItem("TG", "Telegram", "Твой новый клиент готовится", "11:32"))
        content.addView(chatItem("FR", "Друзья", "Привет! Как дела?", "Вчера"))
        content.addView(chatItem("DEV", "Разработка", "Работа над Dark3D", "Пн"))

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        root.addView(bottomNavigation())

        setContentView(root)
    }

    private fun header(): View {
        val row = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(8), 0, dp(20))
        }

        val title = TextView(this).apply {
            text = "TELEGRAM"
            textSize = 25f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(white)
            letterSpacing = 0.08f
        }

        val badge = TextView(this).apply {
            text = "  DARK3D  "
            textSize = 10f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(blue)
            background = rounded(panel, 14f)
            setPadding(dp(8), dp(7), dp(8), dp(7))
        }

        row.addView(title)
        row.addView(badge)

        val spacer = View(this)
        row.addView(
            spacer,
            LinearLayout.LayoutParams(0, 1, 1f)
        )

        val profile = TextView(this).apply {
            text = "Q"
            textSize = 19f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(white)
            background = rounded(Color.rgb(31, 87, 140), 50f)
        }

        row.addView(profile, LinearLayout.LayoutParams(dp(44), dp(44)))

        return row
    }

    private fun sectionTitle(value: String): TextView {
        return TextView(this).apply {
            text = value
            textSize = 21f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(white)
            setPadding(0, dp(12), 0, dp(14))
        }
    }

    private fun searchBox(): View {
        return TextView(this).apply {
            text = "⌕    Поиск сообщений"
            textSize = 15f
            setTextColor(muted)
            background = rounded(panel, 18f)
            setPadding(dp(17), dp(15), dp(17), dp(15))
        }.also {
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.bottomMargin = dp(18)
            it.layoutParams = params
        }
    }

    private fun chatItem(
        initials: String,
        name: String,
        message: String,
        time: String
    ): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(13), dp(12), dp(13))
            background = rounded(panel, 20f)
        }

        val avatar = TextView(this).apply {
            text = initials
            textSize = 14f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(white)
            background = rounded(Color.rgb(25, 75, 120), 50f)
        }

        row.addView(avatar, LinearLayout.LayoutParams(dp(48), dp(48)))

        val info = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }

        val nameView = TextView(this).apply {
            text = name
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(white)
        }

        val messageView = TextView(this).apply {
            text = message
            textSize = 13f
            setTextColor(muted)
            maxLines = 1
        }

        info.addView(nameView)
        info.addView(messageView)

        row.addView(
            info,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val timeView = TextView(this).apply {
            text = time
            textSize = 11f
            setTextColor(blue)
        }

        row.addView(timeView)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = dp(10)
        row.layoutParams = params

        row.setOnClickListener {
            Toast.makeText(this, "Подключение Telegram будет добавлено через TDLib", Toast.LENGTH_SHORT).show()
        }

        return row
    }

    private fun bottomNavigation(): View {
        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            background = rounded(panel, 20f)
            setPadding(0, dp(13), 0, dp(13))
        }

        val items = listOf(
            "Чаты",
            "Контакты",
            "Профиль",
            "Настройки"
        )

        items.forEachIndexed { index, item ->
            val tab = TextView(this).apply {
                text = item
                textSize = 11f
                gravity = Gravity.CENTER
                setTextColor(if (index == 0) blue else muted)
                setOnClickListener {
                    Toast.makeText(this@MainActivity, item, Toast.LENGTH_SHORT).show()
                }
            }

            nav.addView(
                tab,
                LinearLayout.LayoutParams(0, dp(35), 1f)
            )
        }

        return nav
    }

    private fun rounded(color: Int, radius: Float): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius)
            setStroke(dp(1), Color.rgb(35, 54, 79))
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun dp(value: Float): Float =
        value * resources.displayMetrics.density
}
