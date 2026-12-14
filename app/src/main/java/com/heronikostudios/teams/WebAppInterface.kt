package com.heronikostudios.teams

import android.content.Context
import android.webkit.JavascriptInterface

/**
 * Receives events from the injected JS running inside the Teams web page.
 * All methods are called on a background WebView JS thread — keep them cheap
 * and thread-safe.
 */
class WebAppInterface(private val context: Context) {

    @JavascriptInterface
    fun onMessage(title: String?, body: String?, tag: String?, chatId: String?) {
        val safeTitle = (title ?: "Teams").take(120)
        val safeBody = (body ?: "").take(500)
        val safeTag = (tag ?: System.currentTimeMillis().toString()).take(64)
        val safeChatId = (chatId ?: "").take(256)
        NotificationHelper.showMessage(
            context,
            safeTitle,
            safeBody,
            safeTag,
            safeChatId
        )
    }

    @JavascriptInterface
    fun onIncomingCall(caller: String?, callId: String?) {
        val safeCaller = (caller ?: context.getString(R.string.unknown_caller)).take(120)
        val safeCallId = (callId ?: "").take(64)
        NotificationHelper.showIncomingCall(
            context,
            safeCaller,
            safeCallId
        )
    }

    @JavascriptInterface
    fun onCallEnded(@Suppress("UNUSED_PARAMETER") callId: String?) {
        NotificationHelper.cancelCall(context)
    }

    /** Connected-call state → switch Android audio routing for the call. */
    @JavascriptInterface
    fun onCallStateChanged(active: Boolean) {
        CallAudio.setInCall(context, active)
    }

    /**
     * Real OS-level permission state, bridged to the page so our document-start
     * shim can make navigator.permissions.query() report the truth (WebView
     * never surfaces an already-granted mic/camera permission via that API).
     */
    @JavascriptInterface
    fun micGranted(): Boolean =
        androidx.core.content.ContextCompat.checkSelfPermission(
            context, android.Manifest.permission.RECORD_AUDIO
        ) == android.content.pm.PackageManager.PERMISSION_GRANTED

    @JavascriptInterface
    fun cameraGranted(): Boolean =
        androidx.core.content.ContextCompat.checkSelfPermission(
            context, android.Manifest.permission.CAMERA
        ) == android.content.pm.PackageManager.PERMISSION_GRANTED

    /** Simple log passthrough for debugging the injected script. */
    @JavascriptInterface
    fun log(msg: String?) {
        if (BuildConfig.DEBUG) {
            android.util.Log.d("TeamsInject", (msg ?: "").take(500))
        }
    }
}
