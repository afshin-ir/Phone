package org.fossify.phone.helpers

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager.IMPORTANCE_DEFAULT
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.provider.CallLog.Calls
import android.telecom.Call
import org.fossify.commons.extensions.hasPermission
import org.fossify.commons.extensions.notificationManager
import org.fossify.commons.helpers.PERMISSION_POST_NOTIFICATIONS
import org.fossify.commons.helpers.PERMISSION_READ_CALL_LOG
import org.fossify.phone.R
import org.fossify.phone.activities.MainActivity

class MissedCallNotificationManager(context: Context) {
    companion object {
        private const val MISSED_CALL_NOTIFICATION_ID = 43
        private const val MISSED_CALL_CHANNEL_ID = "simple_dialer_missed_calls"
        private const val MISSED_CALL_PENDING_INTENT_CODE = 2
        private const val MAX_CALL_LOG_RETRIES = 4
        private const val INITIAL_CALL_LOG_DELAY_MS = 1000L
        private const val CALL_LOG_RETRY_DELAY_MS = 500L
    }

    private val context = context.applicationContext
    private val notificationManager = this.context.notificationManager
    private val handler = Handler(Looper.getMainLooper())

    fun showMissedCallNotification(call: Call) {
        if (!context.hasPermission(PERMISSION_POST_NOTIFICATIONS)) {
            return
        }

        scheduleNotification(call, attempt = 0)
    }

    fun cancelNotification() {
        notificationManager.cancel(MISSED_CALL_NOTIFICATION_ID)
    }

    private fun scheduleNotification(call: Call, attempt: Int) {
        val delay = if (attempt == 0) INITIAL_CALL_LOG_DELAY_MS else CALL_LOG_RETRY_DELAY_MS
        handler.postDelayed({
            val missedCallCount = getUnreadMissedCallCount()
            if (missedCallCount == 0) {
                if (attempt < MAX_CALL_LOG_RETRIES) {
                    scheduleNotification(call, attempt + 1)
                }
                return@postDelayed
            }

            getCallContact(context, call) { callContact ->
                val callerName = callContact.name.ifEmpty { callContact.number }
                    .ifEmpty { context.getString(R.string.unknown_caller) }
                showNotification(callerName, missedCallCount)
            }
        }, delay)
    }

    private fun getUnreadMissedCallCount(): Int {
        if (!context.hasPermission(PERMISSION_READ_CALL_LOG)) {
            return 0
        }

        return try {
            val cursor = context.contentResolver.query(
                Calls.CONTENT_URI,
                arrayOf(Calls._ID),
                "${Calls.TYPE} = ? AND ${Calls.NEW} = ?",
                arrayOf(Calls.MISSED_TYPE.toString(), "1"),
                null
            )
            cursor?.use { it.count } ?: 0
        } catch (_: SecurityException) {
            0
        }
    }

    private fun showNotification(callerName: String, missedCallCount: Int) {
        createNotificationChannel()
        val openRecentsIntent = Intent(context, MainActivity::class.java).apply {
            action = Intent.ACTION_VIEW
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val contentIntent = PendingIntent.getActivity(
            context,
            MISSED_CALL_PENDING_INTENT_CODE,
            openRecentsIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = Notification.Builder(context, MISSED_CALL_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_call_missed_vector)
            .setContentTitle(context.getString(R.string.missed_call_notification_title))
            .setContentText(callerName)
            .setContentIntent(contentIntent)
            .setCategory(Notification.CATEGORY_MISSED_CALL)
            .setNumber(missedCallCount)
            .setAutoCancel(true)
            .setOnlyAlertOnce(true)
            .build()

        notificationManager.notify(MISSED_CALL_NOTIFICATION_ID, notification)
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            MISSED_CALL_CHANNEL_ID,
            context.getString(R.string.missed_call_notification_channel),
            IMPORTANCE_DEFAULT
        ).apply {
            setShowBadge(true)
            setSound(null, null)
        }
        notificationManager.createNotificationChannel(channel)
    }
}
