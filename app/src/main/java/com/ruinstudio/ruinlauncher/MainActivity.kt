package com.ruinstudio.ruinlauncher

import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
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
    private val bg = Color.rgb(7, 12, 24)
    private val panel = Color.rgb(17, 27, 45)
    private val panel2 = Color.rgb(23, 37, 59)
    private val cyan = Color.rgb(55, 211, 255)
    private val white = Color.rgb(242, 248, 255)
    private val muted = Color.rgb(151, 172, 198)
    private lateinit var body: LinearLayout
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
            setPadding(dp(18), dp(18), dp(18), dp(12))
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val logo = TextView(this).apply {
            text = "R"
            textSize = 28f
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
            setBackgroundColor(cyan)
            layoutParams = LinearLayout.LayoutParams(dp(48), dp(48))
        }
        header.addView(logo)
        val heading = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }
        heading.addView(label("RUIN LAUNCHER", 19f, white, true))
        heading.addView(label("OFFLINE JAVA PROFILE", 10f, cyan, true))
        header.addView(heading, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        header.addView(label("ALPHA", 10f, cyan, true))
        root.addView(header)

        val line = View(this).apply { setBackgroundColor(panel2) }
        val lineParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(1))
        lineParams.topMargin = dp(18)
        lineParams.bottomMargin = dp(12)
        root.addView(line, lineParams)

        val scroll = ScrollView(this)
        body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 0, 0, dp(12))
        }
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(8), 0, 0)
        }
        listOf("HOME", "VERSIONS", "SETTINGS").forEach { tab ->
            val button = Button(this).apply {
                text = tab
                textSize = 10f
                isAllCaps = false
                setTextColor(if (selectedTab == tab) cyan else muted)
                setBackgroundColor(panel)
                setOnClickListener {
                    selectedTab = tab
                    showTab()
                    renderNav()
                }
            }
            nav.addView(button, LinearLayout.LayoutParams(0, dp(46), 1f).apply {
                marginEnd = dp(5)
            })
        }
        root.addView(nav)
        setContentView(root)
        showTab()
    }

    private fun renderNav() {
        render()
    }

    private fun showTab() {
        body.removeAllViews()
        when (selectedTab) {
            "VERSIONS" -> versionsScreen()
            "SETTINGS" -> settingsScreen()
            else -> homeScreen()
        }
    }

    private fun homeScreen() {
        body.addView(label("PLAY YOUR WAY.", 25f, white, true), margin(0, 8, 0, 4))
        body.addView(label("No Microsoft sign-in. Just choose a nickname.", 14f, muted, false), margin(0, 0, 0, 18))

        val login = card()
        login.addView(label("OFFLINE NICKNAME", 11f, cyan, true))
        val nickname = EditText(this).apply {
            setSingleLine(true)
            textSize = 16f
            setTextColor(white)
            setHintTextColor(muted)
            hint = "Enter nickname"
            filters = arrayOf(InputFilter.LengthFilter(16), InputFilter { source, _, _, _, _, _ ->
                if (source.toString().matches(Regex("[A-Za-z0-9_]*"))) source else ""
            })
            setBackgroundColor(panel2)
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setText(prefs.getString("offline_nickname", "Player") ?: "Player")
        }
        login.addView(nickname, margin(0, 10, 0, 12))
        val play = actionButton("PLAY OFFLINE")
        play.setOnClickListener {
            val name = nickname.text.toString().trim()
            if (!name.matches(Regex("[A-Za-z0-9_]{3,16}"))) {
                nickname.error = "Use 3–16 letters, numbers or underscores"
                return@setOnClickListener
            }
            prefs.edit().putString("offline_nickname", name).apply()
            Toast.makeText(this, "Nickname saved. Minecraft runtime is not installed yet.", Toast.LENGTH_LONG).show()
        }
        login.addView(play)
        body.addView(login, margin(0, 0, 0, 12))

        val status = card()
        status.addView(label("RUNTIME STATUS", 11f, cyan, true))
        status.addView(label("NOT INSTALLED", 21f, white, true), margin(0, 8, 0, 4))
        status.addView(label("Offline profile is ready, but the game files, Java runtime and renderer still need to be added before Play can launch Minecraft.", 13f, muted, false))
        body.addView(status, margin(0, 0, 0, 12))

        val profile = card()
        profile.addView(label("DEVICE PROFILE", 11f, cyan, true))
        profile.addView(label("Entry-level Android", 17f, white, true), margin(0, 8, 0, 4))
        profile.addView(label("The interface is designed to stay light. FPS will depend on the future runtime, game version and settings.", 13f, muted, false))
        body.addView(profile, margin(0, 0, 0, 12))
        body.addView(label("BUILD 0.1.1 • ORIGINAL RUINSTUDIO CODE", 10f, muted, true), margin(2, 12, 0, 0))
    }

    private fun versionsScreen() {
        body.addView(label("VERSIONS", 25f, white, true), margin(0, 8, 0, 4))
        body.addView(label("Choose a target version for the future runtime.", 13f, muted, false), margin(0, 0, 0, 16))
        val versions = listOf("1.21.4", "1.20.4", "1.19.4", "1.16.5", "1.12.2")
        val selected = prefs.getString("version", "1.20.4") ?: "1.20.4"
        versions.forEach { version ->
            val row = card()
            row.orientation = LinearLayout.HORIZONTAL
            row.gravity = Gravity.CENTER_VERTICAL
            row.addView(label("Minecraft Java  $version", 15f, white, true), LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
            val pick = actionButton(if (selected == version) "SELECTED" else "SELECT")
            pick.textSize = 10f
            pick.setOnClickListener {
                prefs.edit().putString("version", version).apply()
                showTab()
            }
            row.addView(pick, LinearLayout.LayoutParams(dp(100), dp(42)))
            body.addView(row, margin(0, 0, 0, 8))
        }
        body.addView(label("These are saved preferences only. No game files are downloaded or launched yet.", 12f, muted, false), margin(0, 8, 0, 0))
    }

    private fun settingsScreen() {
        body.addView(label("SETTINGS", 25f, white, true), margin(0, 8, 0, 4))
        body.addView(label("Lightweight defaults for entry-level phones.", 13f, muted, false), margin(0, 0, 0, 16))
        val renderDistance = prefs.getInt("render_distance", 6)
        val ram = prefs.getInt("memory_mb", 1024)
        settingSlider("Render distance", "Chunks: ", renderDistance, 2, 12, "render_distance", " chunks")
        settingSlider("Memory budget", "RAM: ", ram, 512, 2048, "memory_mb", " MB", 256)
        val performance = card()
        performance.addView(label("PERFORMANCE PROFILE", 11f, cyan, true))
        performance.addView(label("Balanced", 17f, white, true), margin(0, 8, 0, 4))
        performance.addView(label("Conservative settings are recommended for devices with limited memory. These values will be connected to the runtime when it exists.", 13f, muted, false))
        body.addView(performance, margin(0, 8, 0, 12))
        val reset = actionButton("RESET DEFAULTS")
        reset.setOnClickListener {
            prefs.edit().putInt("render_distance", 6).putInt("memory_mb", 1024).putString("version", "1.20.4").apply()
            showTab()
            Toast.makeText(this, "Defaults restored", Toast.LENGTH_SHORT).show()
        }
        body.addView(reset, margin(0, 4, 0, 0))
    }

    private fun settingSlider(title: String, prefix: String, initial: Int, min: Int, max: Int, key: String, suffix: String, step: Int = 1) {
        val box = card()
        box.addView(label(title.uppercase(), 11f, cyan, true))
        val value = label(prefix + initial + suffix, 15f, white, true)
        box.addView(value, margin(0, 8, 0, 0))
        val seek = SeekBar(this).apply {
            this.max = (max - min) / step
            progress = ((initial.coerceIn(min, max) - min) / step)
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
        box.addView(seek, margin(0, 4, 0, 0))
        body.addView(box, margin(0, 0, 0, 8))
    }

    private fun card(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(16), dp(16), dp(16))
        setBackgroundColor(panel)
    }

    private fun label(textValue: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = textValue
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }

    private fun actionButton(caption: String): Button = Button(this).apply {
        text = caption
        textSize = 13f
        isAllCaps = false
        setTextColor(Color.BLACK)
        setBackgroundTintList(android.content.res.ColorStateList.valueOf(cyan))
    }

    private fun margin(left: Int, top: Int, right: Int, bottom: Int) =
        LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            setMargins(dp(left), dp(top), dp(right), dp(bottom))
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}