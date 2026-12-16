package com.heronikostudios.teams

import android.content.Context
import android.text.InputType
import android.util.AttributeSet
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection
import android.webkit.WebView

/**
 * WebView that refuses to report itself as hidden.
 *
 * When the hosting Activity goes to the background, Android dispatches a
 * window-visibility change to the WebView. Chromium reacts by throttling the
 * page's JS timers and — after a while — freezing the whole renderer (the Page
 * Lifecycle "frozen" state). That stops Teams' realtime websocket and our
 * in-page toast observer, so new-message notifications silently dry up even
 * though the process is still alive.
 *
 * By always forwarding VISIBLE we keep the renderer "foregrounded" so it never
 * throttles or freezes. The cost is extra battery/CPU while backgrounded, which
 * is the accepted trade-off for a keep-alive wrapper.
 */
class KeepAliveWebView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : WebView(context, attrs) {

    override fun onWindowVisibilityChanged(visibility: Int) {
        // Ignore GONE/INVISIBLE from backgrounding; always look visible.
        super.onWindowVisibilityChanged(View.VISIBLE)
    }

    override fun onCreateInputConnection(outAttrs: EditorInfo): InputConnection? {
        val ic = super.onCreateInputConnection(outAttrs) ?: return null
        val textClass = outAttrs.inputType and InputType.TYPE_MASK_CLASS
        val variation = outAttrs.inputType and InputType.TYPE_MASK_VARIATION
        val isPassword = variation == InputType.TYPE_TEXT_VARIATION_PASSWORD ||
            variation == InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD ||
            variation == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
        if (textClass == InputType.TYPE_CLASS_TEXT && !isPassword) {
            // Teams Web's rich-text compose box re-renders DOM nodes during
            // Android IME composition, desyncing Chromium's composing span and
            // causing Backspace to duplicate words. Disabling IME composing
            // forces direct character commits and clean single-char deletes.
            outAttrs.inputType = (outAttrs.inputType and InputType.TYPE_MASK_VARIATION.inv()) or
                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD or
                InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
        }
        return ic
    }
}
