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

    val bilgi = simge(
        "bilgi",
        "M12,2C6.48,2 2,6.48 2,12s4.48,10 10,10 10,-4.48 10,-10S17.52,2 12,2zM13,17h-2v-6h2v6zM13,9h-2V7h2v2z",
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
