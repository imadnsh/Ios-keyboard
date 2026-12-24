package com.ccboard.keyboard

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class KeyboardView(context: Context, private val send:(String)->Unit) : LinearLayout(context) {
 private val rows=listOf("qwertyuiop","asdfghjkl","zxcvbnm")
 init { orientation=VERTICAL; setPadding(5,8,5,8); setBackgroundColor(Color.rgb(218,222,230))
  rows.forEachIndexed { index,row -> val line=LinearLayout(context).apply { orientation=HORIZONTAL; gravity=Gravity.CENTER; setPadding(0,3,0,3) }
   if(index==2) line.addView(key("⇧",0.9f))
   row.forEach { ch -> line.addView(key(ch.toString(),1f)) }
   if(index==2) line.addView(key("⌫",0.9f))
   addView(line,LayoutParams(LayoutParams.MATCH_PARENT,0,1f))
  }
  val bottom=LinearLayout(context).apply { orientation=HORIZONTAL; gravity=Gravity.CENTER }
  bottom.addView(key("🌐",0.8f)); bottom.addView(key("123",0.9f)); bottom.addView(key(",",0.6f)); bottom.addView(key("space",4f)); bottom.addView(key(".",0.6f)); bottom.addView(key("↵",1f)); addView(bottom,LayoutParams(LayoutParams.MATCH_PARENT,0,1f))
 }
 private fun key(label:String, weight:Float):View = Button(context).apply {
  text=label; textSize=if(label.length>1) 13f else 18f; setTextColor(Color.rgb(35,42,55)); typeface=Typeface.DEFAULT
  isAllCaps=false; minWidth=0; minimumWidth=0; minHeight=0; minimumHeight=0; setPadding(0,0,0,0)
  background=GradientDrawable().apply { setColor(if(label in listOf("space","123","🌐","⇧","⌫","↵")) Color.rgb(190,198,211) else Color.WHITE); cornerRadius=12f }
  setOnClickListener { send(when(label){"space"->" ";"123"->"123";else->label}) }
  layoutParams=LayoutParams(0,LayoutParams.MATCH_PARENT,weight).apply { setMargins(2,2,2,2) }
 }
}
