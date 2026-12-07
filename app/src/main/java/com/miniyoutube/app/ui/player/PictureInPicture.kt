package com.miniyoutube.app.ui.player

import android.app.Activity
import android.app.PendingIntent
import android.app.PictureInPictureParams
import android.app.RemoteAction
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Rect
import android.graphics.drawable.Icon
import android.os.Build
import android.util.Rational
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.core.app.OnPictureInPictureModeChangedProvider
import androidx.core.app.OnUserLeaveHintProvider
import androidx.core.app.PictureInPictureModeChangedInfo
import androidx.core.content.ContextCompat
import androidx.core.util.Consumer
import com.miniyoutube.app.R

private const val ACTION_PLAY = "com.miniyoutube.app.pip.PLAY"
private const val ACTION_PAUSE = "com.miniyoutube.app.pip.PAUSE"
private val VIDEO_ASPECT = Rational(16, 9)

/** Whether the activity is showing as the floating picture-in-picture window. */
@Composable
fun rememberIsInPictureInPicture(): Boolean {
    val activity = LocalActivity.current
    var inPip by remember { mutableStateOf(activity?.isInPictureInPictureMode == true) }
    DisposableEffect(activity) {
        val provider = activity as? OnPictureInPictureModeChangedProvider
        val listener =
            Consumer<PictureInPictureModeChangedInfo> { inPip = it.isInPictureInPictureMode }
        provider?.addOnPictureInPictureModeChangedListener(listener)
        onDispose { provider?.removeOnPictureInPictureModeChangedListener(listener) }
    }
    return inPip
}

/**
 * Lets the player shrink into a floating window when the user leaves the app mid-video.
 *
 * Only while [playing]: leaving with the video paused, or from any other screen, leaves
 * the app as usual. Android 12+ enters the window itself (`setAutoEnterEnabled`, which
 * also animates the swipe home); older versions get it from the user-leave hint. The
 * window carries a play/pause button, since taps on the video itself go to the system's
 * window controls rather than the embed. [sourceRect] is where the video sits in the
 * window, so the system animates from it rather than from the whole screen.
 *
 * The player library pauses on the lifecycle's ON_STOP, and the window keeps the activity
 * paused but not stopped, so playback carries on. Closing the window stops the activity,
 * which pauses the video as it should.
 */
@Composable
fun PictureInPictureEffect(
    playing: Boolean,
    sourceRect: Rect?,
    onPlay: () -> Unit,
    onPause: () -> Unit,
) {
    val activity = LocalActivity.current ?: return
    if (!activity.packageManager.hasSystemFeature(PackageManager.FEATURE_PICTURE_IN_PICTURE)) return
    val play by rememberUpdatedState(onPlay)
    val pause by rememberUpdatedState(onPause)

    DisposableEffect(activity, playing, sourceRect) {
        val params = pipParams(activity, playing, sourceRect, autoEnter = playing)
        activity.setPictureInPictureParams(params)

        val leaveHint = Runnable { if (playing) activity.enterPictureInPictureMode(params) }
        val hintProvider =
            (activity as? OnUserLeaveHintProvider).takeIf {
                Build.VERSION.SDK_INT < Build.VERSION_CODES.S
            }
        hintProvider?.addOnUserLeaveHintListener(leaveHint)

        onDispose {
            hintProvider?.removeOnUserLeaveHintListener(leaveHint)
            // Leaving the player screen must not leave auto-enter switched on behind it.
            activity.setPictureInPictureParams(
                pipParams(activity, playing, sourceRect, autoEnter = false),
            )
        }
    }

    DisposableEffect(activity) {
        val receiver =
            object : BroadcastReceiver() {
                override fun onReceive(
                    context: Context,
                    intent: Intent,
                ) {
                    when (intent.action) {
                        ACTION_PLAY -> play()
                        ACTION_PAUSE -> pause()
                    }
                }
            }
        val filter =
            IntentFilter().apply {
                addAction(ACTION_PLAY)
                addAction(ACTION_PAUSE)
            }
        // Not exported: the window's buttons send their PendingIntents as this app.
        ContextCompat.registerReceiver(
            activity,
            receiver,
            filter,
            ContextCompat.RECEIVER_NOT_EXPORTED,
        )
        onDispose { activity.unregisterReceiver(receiver) }
    }
}

private fun pipParams(
    activity: Activity,
    playing: Boolean,
    sourceRect: Rect?,
    autoEnter: Boolean,
): PictureInPictureParams {
    val action =
        if (playing) {
            remoteAction(activity, ACTION_PAUSE, R.drawable.ic_pip_pause, "Pause")
        } else {
            remoteAction(activity, ACTION_PLAY, R.drawable.ic_pip_play, "Play")
        }
    val builder =
        PictureInPictureParams
            .Builder()
            .setAspectRatio(VIDEO_ASPECT)
            .setActions(listOf(action))
            .setSourceRectHint(sourceRect)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        // Video content: a crossfade on resize, not a stretched snapshot of the old frame.
        builder.setAutoEnterEnabled(autoEnter).setSeamlessResizeEnabled(false)
    }
    return builder.build()
}

private fun remoteAction(
    context: Context,
    action: String,
    icon: Int,
    title: String,
): RemoteAction {
    val intent =
        PendingIntent.getBroadcast(
            context,
            action.hashCode(),
            Intent(action).setPackage(context.packageName),
            PendingIntent.FLAG_IMMUTABLE,
        )
    return RemoteAction(Icon.createWithResource(context, icon), title, title, intent)
}
