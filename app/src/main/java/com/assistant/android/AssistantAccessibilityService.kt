package com.assistant.android

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.util.Log
import android.view.accessibility.AccessibilityEvent

/**
 * Runs only after the user explicitly enables this service in Android Settings.
 * This baseline does not inspect, log, store, or transmit window text.
 */
class AssistantAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Deliberately ignore event text and window contents in this baseline.
        if (event != null) {
            Log.d(TAG, "Accessibility event type=${event.eventType}")
        }
    }

    override fun onInterrupt() {
        Log.i(TAG, "Accessibility service interrupted")
    }

    /** Performs a tap only when called by a deliberately implemented user action. */
    fun performTap(x: Float, y: Float, onCompleted: ((Boolean) -> Unit)? = null) {
        val path = Path().apply { moveTo(x, y) }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 80))
            .build()

        dispatchGesture(gesture, object : GestureResultCallback() {
            override fun onCompleted(gestureDescription: GestureDescription?) {
                onCompleted?.invoke(true)
            }

            override fun onCancelled(gestureDescription: GestureDescription?) {
                onCompleted?.invoke(false)
            }
        }, null)
    }

    companion object {
        private const val TAG = "AssistantA11y"
    }
}
