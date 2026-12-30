/*
 * Icon shapes copied from androidx.compose.material:material-icons-extended 1.7.8,
 * Copyright The Android Open Source Project, Apache License 2.0
 * (https://www.apache.org/licenses/LICENSE-2.0).
 */
package com.miniyoutube.app.ui.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.materialIcon
import androidx.compose.material.icons.materialPath
import androidx.compose.ui.graphics.vector.ImageVector

// The icons this app uses that material-icons-core does not have. Copied rather than taken
// from material-icons-extended, which holds every Material icon in every style: converting
// all of them for a debug build took about twenty minutes on one core. To add another, copy
// its source from that library in the same way.

val Icons.Outlined.NotificationsOff: ImageVector by lazy {
    materialIcon(name = "Outlined.NotificationsOff") {
        materialPath {
            moveTo(12.0f, 22.0f)
            curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f)
            horizontalLineToRelative(-4.0f)
            curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f)
            close()
            moveTo(12.0f, 6.5f)
            curveToRelative(2.49f, 0.0f, 4.0f, 2.02f, 4.0f, 4.5f)
            verticalLineToRelative(0.1f)
            lineToRelative(2.0f, 2.0f)
            lineTo(18.0f, 11.0f)
            curveToRelative(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f)
            lineTo(13.5f, 4.0f)
            curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
            reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 1.5f)
            verticalLineToRelative(0.68f)
            curveToRelative(-0.24f, 0.06f, -0.47f, 0.15f, -0.69f, 0.23f)
            lineToRelative(1.64f, 1.64f)
            curveToRelative(0.18f, -0.02f, 0.36f, -0.05f, 0.55f, -0.05f)
            close()
            moveTo(5.41f, 3.35f)
            lineTo(4.0f, 4.76f)
            lineToRelative(2.81f, 2.81f)
            curveTo(6.29f, 8.57f, 6.0f, 9.74f, 6.0f, 11.0f)
            verticalLineToRelative(5.0f)
            lineToRelative(-2.0f, 2.0f)
            verticalLineToRelative(1.0f)
            horizontalLineToRelative(14.24f)
            lineToRelative(1.74f, 1.74f)
            lineToRelative(1.41f, -1.41f)
            lineTo(5.41f, 3.35f)
            close()
            moveTo(16.0f, 17.0f)
            lineTo(8.0f, 17.0f)
            verticalLineToRelative(-6.0f)
            curveToRelative(0.0f, -0.68f, 0.12f, -1.32f, 0.34f, -1.9f)
            lineTo(16.0f, 16.76f)
            lineTo(16.0f, 17.0f)
            close()
        }
    }
}

val Icons.AutoMirrored.Outlined.OpenInNew: ImageVector by lazy {
    materialIcon(name = "AutoMirrored.Outlined.OpenInNew", autoMirror = true) {
        materialPath {
            moveTo(19.0f, 19.0f)
            horizontalLineTo(5.0f)
            verticalLineTo(5.0f)
            horizontalLineToRelative(7.0f)
            verticalLineTo(3.0f)
            horizontalLineTo(5.0f)
            curveToRelative(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f)
            verticalLineToRelative(14.0f)
            curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f)
            horizontalLineToRelative(14.0f)
            curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f)
            verticalLineToRelative(-7.0f)
            horizontalLineToRelative(-2.0f)
            verticalLineToRelative(7.0f)
            close()
            moveTo(14.0f, 3.0f)
            verticalLineToRelative(2.0f)
            horizontalLineToRelative(3.59f)
            lineToRelative(-9.83f, 9.83f)
            lineToRelative(1.41f, 1.41f)
            lineTo(19.0f, 6.41f)
            verticalLineTo(10.0f)
            horizontalLineToRelative(2.0f)
            verticalLineTo(3.0f)
            horizontalLineToRelative(-7.0f)
            close()
        }
    }
}

val Icons.Outlined.Subscriptions: ImageVector by lazy {
    materialIcon(name = "Outlined.Subscriptions") {
        materialPath {
            moveTo(4.0f, 6.0f)
            horizontalLineToRelative(16.0f)
            verticalLineToRelative(2.0f)
            lineTo(4.0f, 8.0f)
            close()
            moveTo(6.0f, 2.0f)
            horizontalLineToRelative(12.0f)
            verticalLineToRelative(2.0f)
            lineTo(6.0f, 4.0f)
            close()
            moveTo(20.0f, 10.0f)
            lineTo(4.0f, 10.0f)
            curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f)
            verticalLineToRelative(8.0f)
            curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f)
            horizontalLineToRelative(16.0f)
            curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f)
            verticalLineToRelative(-8.0f)
            curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f)
            close()
            moveTo(20.0f, 20.0f)
            lineTo(4.0f, 20.0f)
            verticalLineToRelative(-8.0f)
            horizontalLineToRelative(16.0f)
            verticalLineToRelative(8.0f)
            close()
            moveTo(10.0f, 12.73f)
            verticalLineToRelative(6.53f)
            lineTo(16.0f, 16.0f)
            close()
        }
    }
}

val Icons.AutoMirrored.Outlined.Undo: ImageVector by lazy {
    materialIcon(name = "AutoMirrored.Outlined.Undo", autoMirror = true) {
        materialPath {
            moveTo(12.5f, 8.0f)
            curveToRelative(-2.65f, 0.0f, -5.05f, 0.99f, -6.9f, 2.6f)
            lineTo(2.0f, 7.0f)
            verticalLineToRelative(9.0f)
            horizontalLineToRelative(9.0f)
            lineToRelative(-3.62f, -3.62f)
            curveToRelative(1.39f, -1.16f, 3.16f, -1.88f, 5.12f, -1.88f)
            curveToRelative(3.54f, 0.0f, 6.55f, 2.31f, 7.6f, 5.5f)
            lineToRelative(2.37f, -0.78f)
            curveTo(21.08f, 11.03f, 17.15f, 8.0f, 12.5f, 8.0f)
            close()
        }
    }
}
