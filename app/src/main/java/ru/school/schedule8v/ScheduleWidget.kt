package ru.school.schedule8v

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.util.Calendar

class ScheduleWidget:AppWidgetProvider() {
 override fun onUpdate(context:Context, manager:AppWidgetManager, ids:IntArray) {
  val day=Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
  val index=if(day in 2..6) day-2 else 0
  val d=Data.days[index]
  val text=d.lessons.take(5).joinToString("\n") { "${it.time}  ${it.name}" } + if(d.lessons.size>5) "\nИ ещё ${d.lessons.size-5} урока" else ""
  ids.forEach { id -> val v=RemoteViews(context.packageName,R.layout.widget_schedule)
   v.setTextViewText(R.id.day,d.name); v.setTextViewText(R.id.lessons,text); manager.updateAppWidget(id,v) }
 }
}