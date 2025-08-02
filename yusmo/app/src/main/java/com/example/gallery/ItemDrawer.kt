package com.example.gallery

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class ItemDrawer(val context: Context): RecyclerView.ItemDecoration() {
   private val paint = Paint().apply {
       color = ContextCompat.getColor(context,R.color.yusmoColor)
       strokeWidth = 8f
   }

    override fun onDraw(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        val listPositions = listOf(4,5,10,11)
        for (i in 0..parent.childCount - 1) {
            val child = parent.getChildAt(i)
            val top = child.bottom.toFloat()
            val bottom = top + 8f
            val position = parent.getChildViewHolder(child).layoutPosition
            if (position in listPositions ) {
                c.drawRect(
                    child.left.toFloat(),
                    top,
                    child.right.toFloat(),
                    bottom,
                    paint
                )
            }
        }
    }

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        outRect.set(0,0,0,10)
    }
}