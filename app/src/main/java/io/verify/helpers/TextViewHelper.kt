package io.verify.helpers

import android.content.Context
import android.graphics.Color
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.widget.TextView
import androidx.core.content.ContextCompat

object TextViewHelper {

    fun makeTextClickable(
        context: Context,
        textView: TextView,
        highlightText: String,
        colorRes: Int,
        onClick: () -> Unit
    ) {
        val fullText = textView.text.toString()
        val spannable = SpannableString(fullText)

        val startIndex = fullText.indexOf(highlightText)
        if (startIndex == -1) return

        val endIndex = startIndex + highlightText.length

        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: android.view.View) {
                onClick()
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = false
                ds.color = ContextCompat.getColor(context, colorRes)
            }
        }

        spannable.setSpan(clickableSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        textView.text = spannable
        textView.movementMethod = LinkMovementMethod.getInstance()
        textView.highlightColor = Color.TRANSPARENT
    }
}
