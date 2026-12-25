package com.deyimsandigi.app

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

object Simgeler {
    private const val KALP =
        "M12,20.5l-1.3,-1.2C5.9,15 3,12.3 3,8.9 3,6.2 5.1,4 7.8,4c1.6,0 3.1,0.7 4.2,1.9C13.1,4.7 14.6,4 16.2,4 18.9,4 21,6.2 21,8.9c0,3.4 -2.9,6.1 -7.7,10.4z"

    val kalpDolu = simge("kalpDolu", KALP)
    val kalpBos = simge("kalpBos", KALP, cizgi = true)
    val liste = simge("liste", "M4,5h16v2.5h-16z M4,10.75h16v2.5h-16z M4,16.5h11v2.5h-11z")
    val test = simge(
        "test",
        "M12,2C6.48,2 2,6.48 2,12s4.48,10 10,10 10,-4.48 10,-10S17.52,2 12,2zM10,17l-5,-5 1.41,-1.41L10,14.17l7.59,-7.59L19,8z",
    )

    val ayarlar = simge(
        "ayarlar",
        "M19.14,12.94c0.04,-0.3 0.06,-0.61 0.06,-0.94 0,-0.32 -0.02,-0.64 -0.07,-0.94l2.03,-1.58c0.18,-0.14 0.23,-0.41 0.12,-0.61l-1.92,-3.32c-0.12,-0.22 -0.37,-0.29 -0.59,-0.22l-2.39,0.96c-0.5,-0.38 -1.03,-0.7 -1.62,-0.94L14.4,2.81c-0.04,-0.24 -0.24,-0.41 -0.48,-0.41h-3.84c-0.24,0 -0.43,0.17 -0.47,0.41L9.25,5.35C8.66,5.59 8.12,5.92 7.63,6.29L5.24,5.33c-0.22,-0.08 -0.47,0 -0.59,0.22L2.74,8.87C2.62,9.08 2.66,9.34 2.86,9.48l2.03,1.58C4.84,11.36 4.8,11.69 4.8,12s0.02,0.64 0.07,0.94l-2.03,1.58c-0.18,0.14 -0.23,0.41 -0.12,0.61l1.92,3.32c0.12,0.22 0.37,0.29 0.59,0.22l2.39,-0.96c0.5,0.38 1.03,0.7 1.62,0.94l0.36,2.54c0.05,0.24 0.24,0.41 0.48,0.41h3.84c0.24,0 0.44,-0.17 0.47,-0.41l0.36,-2.54c0.59,-0.24 1.13,-0.56 1.62,-0.94l2.39,0.96c0.22,0.08 0.47,0 0.59,-0.22l1.92,-3.32c0.12,-0.22 0.07,-0.47 -0.12,-0.61L19.14,12.94zM12,15.6c-1.98,0 -3.6,-1.62 -3.6,-3.6s1.62,-3.6 3.6,-3.6 3.6,1.62 3.6,3.6S13.98,15.6 12,15.6z",
    )

    private fun simge(ad: String, yol: String, cizgi: Boolean = false): ImageVector {
        val renk = SolidColor(Color.Black)
        return ImageVector.Builder(ad, 24.dp, 24.dp, 24f, 24f).addPath(
            pathData = addPathNodes(yol),
            fill = if (cizgi) null else renk,
            stroke = if (cizgi) renk else null,
            strokeLineWidth = if (cizgi) 2f else 0f,
        ).build()
    }
}
