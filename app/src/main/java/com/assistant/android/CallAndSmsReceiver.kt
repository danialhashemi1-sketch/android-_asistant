package com.assistant.android

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * Privacy-preserving receiver scaffold.
 * It deliberately does not extract phone numbers, SMS bodies, contacts, or call history.
 * Implement a concrete feature only with a clear user-facing purpose and runtime consent.
 */
class CallAndSmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            "android.intent.action.PHONE_STATE" ->
                Log.d(TAG, "Phone-state broadcast received; details ignored.")

            "android.provider.Telephony.SMS_RECEIVED" ->
                Log.d(TAG, "SMS broadcast received; message content ignored.")
        }
    }

    companion object {
        private const val TAG = "CallAndSmsReceiver"
    }
}
