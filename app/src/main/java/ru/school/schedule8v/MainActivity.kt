package ru.school.schedule8v

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity: Activity() {
 override fun onCreate(savedInstanceState:Bundle?) { super.onCreate(savedInstanceState)
  window.statusBarColor=Color.rgb(27,29,36); window.navigationBarColor=Color.rgb(27,29,36)
  val root=LinearLayout(this).apply { orientation=1; setPadding(18,24,18,18); setBackgroundColor(Color.rgb(27,29,36)) }
  val title=TextView(this).apply { text="РАСПИСАНИЕ 8В"; textSize=24f; setTextColor(Color.WHITE); gravity=Gravity.CENTER; setPadding(0,8,0,18) }; root.addView(title)
  val tabs=LinearLayout(this).apply { orientation=0 }
  val scroll=ScrollView(this); val list=LinearLayout(this).apply { orientation=1 }; scroll.addView(list)
  fun show(index:Int) { list.removeAllViews(); val d=Data.days[index]
   d.lessons.forEachIndexed { i,l ->
    val card=LinearLayout(this).apply { orientation=1; setPadding(16,12,16,12); setBackgroundColor(Color.rgb(42,45,55)); val p=LinearLayout.LayoutParams(-1,-2); p.setMargins(0,5,0,5); layoutParams=p }
    val n=TextView(this).apply { text="${i+1}. ${l.name}"; textSize=17f; setTextColor(Color.WHITE) }
    val t=TextView(this).apply { text=l.time; textSize=14f; setTextColor(Color.rgb(170,190,220)) }
    card.addView(n); card.addView(t); list.addView(card)
   }
  }
  Data.days.forEachIndexed { i,d -> val b=Button(this).apply { text=d.name.take(2); textSize=12f; setOnClickListener { show(i) } }; tabs.addView(b,LinearLayout.LayoutParams(0,-2,1f)) }
  root.addView(tabs); root.addView(scroll,LinearLayout.LayoutParams(-1,0,1f)); setContentView(root)
  val today=java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_WEEK); show(if(today in 2..6) today-2 else 0)
 }
}