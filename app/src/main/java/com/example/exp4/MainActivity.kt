package com.example.exp4

import android.graphics.Color
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity(),
    GestureDetector.OnGestureListener,
    GestureDetector.OnDoubleTapListener {

    private lateinit var gestureDetector: GestureDetector
    private lateinit var textView: TextView
    private lateinit var layout: ConstraintLayout

    private var lastClickTime = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.textView)
        val btnClick = findViewById<Button>(R.id.btnClick)
        val btnLong = findViewById<Button>(R.id.btnLong)
        layout = findViewById(R.id.mainLayout)
        val bgView = findViewById<View>(R.id.bgView)
        gestureDetector = GestureDetector(this, this)
        gestureDetector.setOnDoubleTapListener(this)

        // 🔵 EVENT 1 + 5: Click + Double Click
        btnClick.setOnClickListener {
            val currentTime = System.currentTimeMillis()

            if (currentTime - lastClickTime < 500) {
                // Double Click
                Toast.makeText(this, "Double Click!", Toast.LENGTH_SHORT).show()
                textView.text = "Button Double Clicked!"
            } else {
                // Single Click
                bgView.setBackgroundColor(Color.CYAN)
                textView.text = "Button Clicked!"
            }

            lastClickTime = currentTime
        }

        // 🔵 EVENT 2: Long Click
        btnLong.setOnLongClickListener {
            Toast.makeText(this, "Long Press Detected!", Toast.LENGTH_SHORT).show()
            true
        }
    }

    // 🟢 Gesture Handling
    override fun onTouchEvent(event: MotionEvent): Boolean {
        return gestureDetector.onTouchEvent(event)
    }

    // 🟢 Gesture 1: Single Tap
    override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
        textView.text = "Single Tap 👆"
        return true
    }

    // 🟢 Gesture 2: Double Tap
    override fun onDoubleTap(e: MotionEvent): Boolean {
        textView.text = "Double Tap ✌️"
        return true
    }

    // 🟢 Gesture 3: Swipe
    override fun onFling(
        e1: MotionEvent?, e2: MotionEvent,
        velocityX: Float, velocityY: Float
    ): Boolean {
        if (e1 != null) {
            if (e1.x < e2.x) {
                textView.text = "Swiped Right 👉"
            } else {
                textView.text = "Swiped Left 👈"
            }
        }
        return true
    }

    // 🟢 Gesture 4: Long Press
    override fun onLongPress(e: MotionEvent) {
        textView.text = "Screen Long Press 🖐"
    }

    // Required methods
    override fun onDown(e: MotionEvent) = true
    override fun onShowPress(e: MotionEvent) {}
    override fun onSingleTapUp(e: MotionEvent) = false
    override fun onScroll(e1: MotionEvent?, e2: MotionEvent, dX: Float, dY: Float) = false
    override fun onDoubleTapEvent(e: MotionEvent) = false
}