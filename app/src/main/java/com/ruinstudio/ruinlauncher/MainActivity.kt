package com.ruinstudio.ruinlauncher

import android.app.Activity
import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.DecelerateInterpolator
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.InputFilter
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(7, 10, 18)
    private val panel = Color.rgb(17, 23, 36)
    private val panelRaised = Color.rgb(23, 32, 49)
    private val cyan = Color.rgb(46, 210, 250)
    private val white = Color.rgb(244, 247, 252)
    private val muted = Color.rgb(139, 153, 176)
    private val green = Color.rgb(94, 230, 164)
    private lateinit var body: LinearLayout
    private lateinit var nav: LinearLayout
    private val prefs by lazy { getSharedPreferences("ruin_settings", Context.MODE_PRIVATE) }
    private var selectedTab = "HOME"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = 0
        render()
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(18), dp(14), dp(18), dp(8))
        }
        root.addView(header(), margin(0, 0, 0, 14))
        val divider = View(this).apply { setBackgroundColor(Color.rgb(32, 43, 61)) }
        root.addView(divider, LinearLayout.LayoutParams(-1, dp(1)))

        val scroll = ScrollView(this).apply { isFillViewport = false; clipToPadding = false }
        body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(14), 0, dp(12))
        }
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(7), 0, 0)
            background = rounded(panel, 18)
        }
        root.addView(nav, margin(0, 4, 0, 0))
        setContentView(root)
        renderNav()
        showTab()
    }

    private fun header(): View {
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val logo = TextView(this).apply {
            text = "R"
            textSize = 25f
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            setTextColor(Color.rgb(4, 15, 25))
            gravity = Gravity.CENTER
            background = rounded(cyan, 15)
        }
        row.addView(logo, LinearLayout.LayoutParams(dp(46), dp(46)))
        ObjectAnimator.ofFloat(logo, View.SCALE_X, 1f, 1.055f, 1f).apply {
            duration = 2400
            repeatCount = ValueAnimator.INFINITE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
        ObjectAnimator.ofFloat(logo, View.SCALE_Y, 1f, 1.055f, 1f).apply {
            duration = 2400
            repeatCount = ValueAnimator.INFINITE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
        val titles = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(11), 0, 0, 0)
        }
        titles.addView(label("RUIN", 19f, white, true))
        titles.addView(label("LAUNCHER", 10f, cyan, true))
        row.addView(titles, LinearLayout.LayoutParams(0, -2, 1f))
        val chip = label("ALPHA", 10f, cyan, true).apply {
            background = rounded(Color.rgb(18, 49, 66), 50)
            setPadding(dp(11), dp(7), dp(11), dp(7))
        }
        row.addView(chip)
        return row
    }

    private fun renderNav() {
        nav.removeAllViews()
        listOf("HOME" to "Главная", "VERSIONS" to "Версии", "SETTINGS" to "Настройки").forEach { (key, title) ->
            val item = TextView(this).apply {
                text = title
                textSize = 12f
                gravity = Gravity.CENTER
                typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                setTextColor(if (selectedTab == key) cyan else muted)
                setPadding(dp(5), dp(13), dp(5), dp(13))
                setOnClickListener {
                    selectedTab = key
                    renderNav()
                    showTab()
                }
            }
            nav.addView(item, LinearLayout.LayoutParams(0, -2, 1f))
        }
    }

    private fun showTab() {
        body.animate().cancel()
        body.alpha = 0f
        body.translationY = dp(10).toFloat()
        body.removeAllViews()
        when (selectedTab) {
            "VERSIONS" -> versionsScreen()
            "SETTINGS" -> settingsScreen()
            else -> homeScreen()
        }
        body.animate().alpha(1f).translationY(0f).setDuration(260)
            .setInterpolator(DecelerateInterpolator()).start()
    }

    private fun homeScreen() {
        body.addView(label("ТВОЯ ИГРА. ТВОИ ПРАВИЛА.", 22f, white, true), margin(0, 2, 0, 5))
        body.addView(label("Минималистичный лаунчер для Android", 13f, muted, false), margin(0, 0, 0, 17))

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(19, 57, 79), Color.rgb(17, 29, 48), Color.rgb(16, 22, 36))
            ).apply { cornerRadius = dp(20).toFloat(); setStroke(dp(1), Color.rgb(35, 94, 119)) }
        }
        val tagRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        tagRow.addView(label("RUINSTUDIO  /  JAVA", 10f, cyan, true), LinearLayout.LayoutParams(0, -2, 1f))
        tagRow.addView(label("● ПРОФИЛЬ ОФЛАЙН", 9f, green, true))
        hero.addView(tagRow)
        hero.addView(label("Время играть.", 28f, white, true), margin(0, 22, 0, 4))
        hero.addView(label("Без аккаунта Microsoft. Просто выбери ник.", 13f, Color.rgb(181, 198, 218), false), margin(0, 0, 0, 18))

        val versionRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(11), dp(12), dp(11))
            background = rounded(Color.rgb(11, 21, 35), 12)
        }
        val versionTexts = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        versionTexts.addView(label("ВЕРСИЯ ИГРЫ", 9f, muted, true))
        versionTexts.addView(label("Minecraft Java  ·  ${prefs.getString("version", "1.20.4")}", 14f, white, true), margin(0, 3, 0, 0))
        versionRow.addView(versionTexts, LinearLayout.LayoutParams(0, -2, 1f))
        versionRow.addView(label("ИЗМЕНИТЬ  ›", 10f, cyan, true))
        versionRow.setOnClickListener { selectedTab = "VERSIONS"; renderNav(); showTab() }
        hero.addView(versionRow)
        body.addView(hero, margin(0, 0, 0, 14))
        hero.alpha = 0f
        hero.translationY = dp(14).toFloat()
        hero.animate().alpha(1f).translationY(0f).setDuration(420)
            .setInterpolator(DecelerateInterpolator()).start()
        val heroGlow = ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 3600
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.REVERSE
            addUpdateListener { animator ->
                val t = animator.animatedValue as Float
                hero.background = GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    intArrayOf(
                        Color.rgb((19 + 5 * t).toInt(), (57 + 10 * t).toInt(), (79 + 12 * t).toInt()),
                        Color.rgb(17, 29, 48),
                        Color.rgb(16, 22, 36)
                    )
                ).apply { cornerRadius = dp(20).toFloat(); setStroke(dp(1), Color.rgb(35, (94 + 18 * t).toInt(), (119 + 18 * t).toInt())) }
            }
        }
        heroGlow.start()

        val profile = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(14), dp(15), dp(14))
            background = rounded(panel, 16)
        }
        profile.addView(label("ИГРОВОЙ НИК", 10f, muted, true), margin(0, 0, 0, 8))
        val nameRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val nickname = EditText(this).apply {
            setSingleLine(true)
            textSize = 15f
            setTextColor(white)
            setHintTextColor(muted)
            hint = "Например, RuinPlayer"
            filters = arrayOf(InputFilter.LengthFilter(16), InputFilter { source, _, _, _, _, _ ->
                if (source.toString().matches(Regex("[A-Za-z0-9_]*"))) source else ""
            })
            background = rounded(panelRaised, 10)
            setPadding(dp(12), dp(10), dp(12), dp(10))
            setText(prefs.getString("offline_nickname", "") ?: "")
        }
        nameRow.addView(nickname, LinearLayout.LayoutParams(0, dp(48), 1f))
        profile.addView(nameRow)
        val play = TextView(this).apply {
            text = "▶     ИГРАТЬ"
            textSize = 15f
            gravity = Gravity.CENTER
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            setTextColor(Color.rgb(4, 18, 28))
            background = rounded(cyan, 12)
            setPadding(dp(12), dp(15), dp(12), dp(15))
            setOnClickListener {
                val name = nickname.text.toString().trim()
                if (!name.matches(Regex("[A-Za-z0-9_]{3,16}"))) {
                    nickname.error = "Ник: 3–16 символов, латиница, цифры или _"
                    return@setOnClickListener
                }
                prefs.edit().putString("offline_nickname", name).apply()
                Toast.makeText(this@MainActivity, "Профиль сохранён. Игровой движок пока не подключён.", Toast.LENGTH_LONG).show()
            }
        }
        profile.addView(play, margin(0, 10, 0, 0))
        ObjectAnimator.ofFloat(play, View.ALPHA, 1f, 0.88f, 1f).apply {
            duration = 2200
            repeatCount = ValueAnimator.INFINITE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
        play.setOnTouchListener { view, event ->
            when (event.action) {
                android.view.MotionEvent.ACTION_DOWN -> view.animate().scaleX(0.975f).scaleY(0.975f).setDuration(80).start()
                android.view.MotionEvent.ACTION_UP, android.view.MotionEvent.ACTION_CANCEL ->
                    view.animate().scaleX(1f).scaleY(1f).setDuration(140).start()
            }
            false
        }
        body.addView(profile, margin(0, 0, 0, 14))

        val status = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14), dp(12), dp(14), dp(12))
            background = rounded(Color.rgb(27, 31, 43), 13)
        }
        val dot = TextView(this).apply { text = "●"; textSize = 12f; setTextColor(Color.rgb(255, 190, 87)) }
        status.addView(dot, margin(0, 0, 10, 0))
        val statusText = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        statusText.addView(label("ДВИЖОК НЕ ПОДКЛЮЧЁН", 10f, white, true))
        statusText.addView(label("Пока доступен только интерфейс профиля", 11f, muted, false), margin(0, 3, 0, 0))
        status.addView(statusText)
        body.addView(status)
        body.addView(label("RUIN LAUNCHER  •  РАННЯЯ ALPHA", 9f, Color.rgb(79, 94, 116), true), margin(2, 16, 0, 0))
    }

    private fun versionsScreen() {
        body.addView(label("Версии", 26f, white, true), margin(0, 3, 0, 5))
        body.addView(label("Выбери версию для будущего игрового движка.", 13f, muted, false), margin(0, 0, 0, 16))
        val versions = listOf("1.21.4", "1.20.4", "1.19.4", "1.16.5", "1.12.2")
        val selected = prefs.getString("version", "1.20.4") ?: "1.20.4"
        versions.forEach { version ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(15), dp(14), dp(12), dp(14))
                background = rounded(if (selected == version) Color.rgb(17, 48, 64) else panel, 14)
            }
            val info = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            info.addView(label("MINECRAFT JAVA", 9f, cyan, true))
            info.addView(label(version, 17f, white, true), margin(0, 3, 0, 0))
            row.addView(info, LinearLayout.LayoutParams(0, -2, 1f))
            row.addView(label(if (selected == version) "✓ ВЫБРАНА" else "ВЫБРАТЬ  ›", 10f, if (selected == version) green else muted, true))
            row.setOnClickListener {
                prefs.edit().putString("version", version).apply()
                showTab()
            }
            body.addView(row, margin(0, 0, 0, 8))
        }
        body.addView(label("Выбор сохраняется локально. Игровые файлы пока не загружаются.", 12f, muted, false), margin(0, 10, 0, 0))
    }

    private fun settingsScreen() {
        body.addView(label("Настройки", 26f, white, true), margin(0, 3, 0, 5))
        body.addView(label("Предварительные параметры для слабых устройств.", 13f, muted, false), margin(0, 0, 0, 16))
        settingSlider("Дальность прорисовки", "", prefs.getInt("render_distance", 6), 2, 12, "render_distance", " чанков")
        settingSlider("Лимит памяти", "", prefs.getInt("memory_mb", 1024), 512, 2048, "memory_mb", " МБ", 256)
        val reset = TextView(this).apply {
            text = "СБРОСИТЬ НАСТРОЙКИ"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(cyan)
            background = rounded(panelRaised, 12)
            setPadding(dp(12), dp(15), dp(12), dp(15))
            setOnClickListener {
                prefs.edit().putInt("render_distance", 6).putInt("memory_mb", 1024).putString("version", "1.20.4").apply()
                showTab()
                Toast.makeText(this@MainActivity, "Настройки сброшены", Toast.LENGTH_SHORT).show()
            }
        }
        body.addView(reset, margin(0, 8, 0, 0))
        body.addView(label("Настройки начнут влиять на игру после подключения движка.", 12f, muted, false), margin(0, 12, 0, 0))
    }

    private fun settingSlider(title: String, prefix: String, initial: Int, min: Int, max: Int, key: String, suffix: String, step: Int = 1) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(15), dp(15), dp(12))
            background = rounded(panel, 14)
        }
        box.addView(label(title.uppercase(), 10f, cyan, true))
        val value = label(prefix + initial + suffix, 15f, white, true)
        box.addView(value, margin(0, 7, 0, 0))
        val seek = SeekBar(this).apply {
            this.max = (max - min) / step
            progress = ((initial.coerceIn(min, max) - min) / step)
            progressTintList = android.content.res.ColorStateList.valueOf(cyan)
            thumbTintList = android.content.res.ColorStateList.valueOf(cyan)
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                    val v = min + progress * step
                    value.text = prefix + v + suffix
                    if (fromUser) prefs.edit().putInt(key, v).apply()
                }
                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })
        }
        box.addView(seek)
        body.addView(box, margin(0, 0, 0, 9))
    }

    private fun rounded(color: Int, radiusDp: Int): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = dp(radiusDp).toFloat() }

    private fun label(textValue: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = textValue
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)
        }

    private fun margin(left: Int, top: Int, right: Int, bottom: Int) =
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            setMargins(dp(left), dp(top), dp(right), dp(bottom))
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}