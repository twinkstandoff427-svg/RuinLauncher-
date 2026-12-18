package com.ruinstudio.ruinlauncher

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(7, 13, 29)
    private val panel = Color.rgb(16, 27, 52)
    private val cyan = Color.rgb(51, 205, 255)
    private val muted = Color.rgb(160, 181, 210)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = 0

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(18), dp(22), dp(24))
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply { addView(root) }

        val brand = TextView(this).apply {
            text = "RUIN\nLAUNCHER"
            textSize = 32f
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            setTextColor(Color.WHITE)
            letterSpacing = 0.08f
            gravity = Gravity.CENTER
        }
        root.addView(brand, matchWrap())

        val subtitle = TextView(this).apply {
            text = "MINECRAFT • MOBILE"
            textSize = 12f
            letterSpacing = 0.22f
            gravity = Gravity.CENTER
            setTextColor(cyan)
            setPadding(0, dp(8), 0, dp(24))
        }
        root.addView(subtitle, matchWrap())

        val status = TextView(this).apply {
            text = "LAUNCHER READY\n\nThis is the first installable RuinLauncher shell. It can open a compatible Minecraft launcher already installed on your phone."
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(dp(18), dp(18), dp(18), dp(18))
            setBackgroundColor(panel)
        }
        root.addView(status, matchWrap())

        val play = Button(this).apply {
            text = "PLAY MINECRAFT"
            textSize = 16f
            isAllCaps = false
            setTextColor(Color.BLACK)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(cyan))
            setOnClickListener { openMinecraftLauncher() }
        }
        val playParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56))
        playParams.topMargin = dp(22)
        root.addView(play, playParams)

        val serverTitle = TextView(this).apply {
            text = "SERVER"
            textSize = 12f
            typeface = Typeface.DEFAULT_BOLD
            letterSpacing = 0.16f
            setTextColor(cyan)
            setPadding(0, dp(26), 0, dp(8))
        }
        root.addView(serverTitle, matchWrap())

        val server = TextView(this).apply {
            text = "RuinWorld\nAdd your server address in Minecraft multiplayer."
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(dp(18), dp(16), dp(18), dp(16))
            setBackgroundColor(panel)
        }
        root.addView(server, matchWrap())

        val note = TextView(this).apply {
            text = "DEVICE PROFILE\nDesigned to stay lightweight on entry-level Android phones. Actual FPS depends on the device, Minecraft version, render distance and game settings."
            textSize = 13f
            setTextColor(muted)
            setPadding(dp(2), dp(24), dp(2), dp(10))
        }
        root.addView(note, matchWrap())

        val help = Button(this).apply {
            text = "GET MINECRAFT LAUNCHER"
            isAllCaps = false
            setOnClickListener {
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/PojavLauncherTeam/PojavLauncher")))
                } catch (_: Exception) {
                    Toast.makeText(this@MainActivity, "Could not open browser", Toast.LENGTH_SHORT).show()
                }
            }
        }
        root.addView(help, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)))
        setContentView(scroll)
    }

    private fun openMinecraftLauncher() {
        val packages = listOf("net.kdt.pojavlaunch", "net.kdt.pojavlaunch.debug")
        for (packageName in packages) {
            val intent = packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                startActivity(intent)
                return
            }
        }
        Toast.makeText(this, "Install a compatible Minecraft Java launcher first.", Toast.LENGTH_LONG).show()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}
