package ru.school.schedule8v

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Calendar
import java.util.Locale

class MainActivity : Activity() {
    private val bg = Color.rgb(15, 19, 30)
    private val panel = Color.rgb(27, 34, 50)
    private val muted = Color.rgb(155, 169, 193)
    private val accent = Color.rgb(111, 145, 255)
    private lateinit var list: LinearLayout
    private lateinit var dayTabs: LinearLayout
    private var selected = 0

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun rounded(color: Int, radius: Int = 18): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = dp(radius).toFloat() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(18), dp(20), dp(12))
            setBackgroundColor(bg)
        }
        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = TextView(this).apply {
            text = "8В"; textSize = 17f; setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD; gravity = Gravity.CENTER
            background = rounded(accent, 14)
            layoutParams = LinearLayout.LayoutParams(dp(48), dp(48))
        }
        val heading = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; setPadding(dp(12), 0, 0, 0)
        }
        heading.addView(TextView(this).apply {
            text = "Моё расписание"; textSize = 21f
            setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD
        })
        heading.addView(TextView(this).apply {
            text = "ШКОЛЬНАЯ НЕДЕЛЯ"; textSize = 10f; letterSpacing = 0.13f
            setTextColor(muted); setPadding(0, dp(3), 0, 0)
        })
        top.addView(brand); top.addView(heading); root.addView(top)

        val date = TextView(this).apply {
            text = SimpleDateFormat("EEEE, d MMMM", Locale("ru")).format(Date())
                .replaceFirstChar { it.uppercase() }
            textSize = 13f; setTextColor(muted)
            setPadding(0, dp(20), 0, dp(14))
        }
        root.addView(date)

        dayTabs = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL; background = rounded(panel, 16)
            setPadding(dp(5), dp(5), dp(5), dp(5))
        }
        listOf("ПН", "ВТ", "СР", "ЧТ", "ПТ").forEachIndexed { index, label ->
            val tab = TextView(this).apply {
                text = label; textSize = 12f; typeface = Typeface.DEFAULT_BOLD
                gravity = Gravity.CENTER; setOnClickListener { showDay(index) }
            }
            dayTabs.addView(tab, LinearLayout.LayoutParams(0, dp(42), 1f))
        }
        root.addView(dayTabs)

        root.addView(TextView(this).apply {
            text = "УРОКИ"; textSize = 11f; letterSpacing = 0.15f
            typeface = Typeface.DEFAULT_BOLD; setTextColor(muted)
            setPadding(0, dp(20), 0, dp(12))
        })
        val scroll = ScrollView(this).apply { clipToPadding = false }
        list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(list)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        root.addView(TextView(this).apply {
            text = "Расписание класса 8В"; textSize = 11f
            gravity = Gravity.CENTER; setTextColor(Color.rgb(104, 119, 145))
            setPadding(0, dp(10), 0, 0)
        })
        setContentView(root)

        val today = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
        showDay(if (today in 2..6) today - 2 else 0)
    }

    private fun showDay(index: Int) {
        selected = index
        for (i in 0 until dayTabs.childCount) {
            val tab = dayTabs.getChildAt(i) as TextView
            tab.setTextColor(if (i == selected) Color.WHITE else muted)
            tab.background = if (i == selected) rounded(accent, 12) else rounded(Color.TRANSPARENT, 12)
        }
        list.removeAllViews()
        Data.days[index].lessons.forEachIndexed { i, lesson ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL
                background = rounded(panel, 17); setPadding(dp(14), dp(13), dp(14), dp(13))
                layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) }
            }
            val number = TextView(this).apply {
                text = "%02d".format(i + 1); textSize = 12f
                typeface = Typeface.DEFAULT_BOLD; setTextColor(accent); gravity = Gravity.CENTER
                background = rounded(Color.rgb(39, 50, 76), 11)
                layoutParams = LinearLayout.LayoutParams(dp(38), dp(38))
            }
            val info = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL; setPadding(dp(12), 0, dp(6), 0)
            }
            info.addView(TextView(this).apply {
                text = lesson.name; textSize = 15f; setTextColor(Color.WHITE)
                typeface = Typeface.DEFAULT_BOLD
            })
            info.addView(TextView(this).apply {
                text = lesson.time; textSize = 12f; setTextColor(muted)
                setPadding(0, dp(4), 0, 0)
            })
            card.addView(number)
            card.addView(info, LinearLayout.LayoutParams(0, -2, 1f))
            list.addView(card)
        }
    }
}