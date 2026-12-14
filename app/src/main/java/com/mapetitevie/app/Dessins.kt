package com.mapetitevie.app

import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*

// GÉNÉRÉ par outils/dessins.py — ne pas modifier à la main.

val NomsCoiffure = listOf("Court", "Hérissé", "Carré", "Queue de cheval", "Couettes", "Longs", "Bouclés", "Chignon", "Tresses", "Bébé", "Raie sur le côté")
val NomsHaut = listOf("T-shirt", "Chemise", "Pull", "Salopette", "Sweat à capuche", "Robe à col")
val NomsAccessoire = listOf("Rien", "Lunettes", "Nœud", "Casquette", "Bandeau", "Boucles d'oreilles", "Bonnet", "Fleur")
val NomsAnimaux = listOf("Chien", "Chat", "Lapin", "Hamster", "Poisson", "Cheval", "Tortue", "Oiseau")
const val NB_YEUX = 4
const val NB_BOUCHES = 3

fun DrawScope.dTete(c: Couleurs, s: Float) {
    drawOval(c.peau, Offset(0.245f * s, 0.4f * s), Size(0.075f * s, 0.12f * s))
    drawOval(c.peau, Offset(0.68f * s, 0.4f * s), Size(0.075f * s, 0.12f * s))
    drawOval(c.peau, Offset(0.27f * s, 0.17f * s), Size(0.46f * s, 0.53f * s))
    drawOval(c.joue, Offset(0.32f * s, 0.52f * s), Size(0.08f * s, 0.045f * s))
    drawOval(c.joue, Offset(0.6f * s, 0.52f * s), Size(0.08f * s, 0.045f * s))
    drawPath(Path().apply { moveTo(0.49f * s, 0.47f * s); cubicTo(0.48f * s, 0.5f * s, 0.5f * s, 0.51f * s, 0.52f * s, 0.5f * s) }, c.peau2, style = Stroke(0.014f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

fun DrawScope.dSourcils(c: Couleurs, s: Float) {
    drawPath(Path().apply { moveTo(0.36f * s, 0.355f * s); cubicTo(0.38f * s, 0.34f * s, 0.42f * s, 0.34f * s, 0.44f * s, 0.35f * s) }, c.chev2, style = Stroke(0.016f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawPath(Path().apply { moveTo(0.56f * s, 0.35f * s); cubicTo(0.58f * s, 0.34f * s, 0.62f * s, 0.34f * s, 0.64f * s, 0.355f * s) }, c.chev2, style = Stroke(0.016f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

fun DrawScope.dRides(c: Couleurs, s: Float) {
    drawPath(Path().apply { moveTo(0.33f * s, 0.47f * s); lineTo(0.31f * s, 0.49f * s) }, c.peau2, style = Stroke(0.008f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawPath(Path().apply { moveTo(0.67f * s, 0.47f * s); lineTo(0.69f * s, 0.49f * s) }, c.peau2, style = Stroke(0.008f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawPath(Path().apply { moveTo(0.42f * s, 0.31f * s); lineTo(0.58f * s, 0.31f * s) }, c.peau2, style = Stroke(0.007f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

fun DrawScope.dTetine(c: Couleurs, s: Float) {
    drawCircle(c.acc, 0.04f * s, Offset(0.5f * s, 0.59f * s))
    drawOval(Color(0xFFFFFFFF), Offset(0.465f * s, 0.575f * s), Size(0.07f * s, 0.03f * s))
}

fun DrawScope.dCou(c: Couleurs, s: Float) {
    drawRoundRect(c.peau, Offset(0.44f * s, 0.64f * s), Size(0.12f * s, 0.15f * s), CornerRadius(0.03f * s))
}

fun DrawScope.dYeux(i: Int, c: Couleurs, s: Float) {
    when (i) {
        0 -> {
            drawOval(Color(0xFFFFFFFF), Offset(0.355f * s, 0.38f * s), Size(0.08f * s, 0.09f * s))
            drawOval(Color(0xFFFFFFFF), Offset(0.565f * s, 0.38f * s), Size(0.08f * s, 0.09f * s))
            drawCircle(c.yeux, 0.032f * s, Offset(0.4f * s, 0.43f * s))
            drawCircle(c.yeux, 0.032f * s, Offset(0.61f * s, 0.43f * s))
            drawCircle(Color(0xFF1B1B1B), 0.016f * s, Offset(0.4f * s, 0.43f * s))
            drawCircle(Color(0xFF1B1B1B), 0.016f * s, Offset(0.61f * s, 0.43f * s))
            drawCircle(Color(0xFFFFFFFF), 0.009f * s, Offset(0.41f * s, 0.418f * s))
            drawCircle(Color(0xFFFFFFFF), 0.009f * s, Offset(0.62f * s, 0.418f * s))
        }
        1 -> {
            drawCircle(Color(0xFF2B1B12), 0.022f * s, Offset(0.4f * s, 0.43f * s))
            drawCircle(Color(0xFF2B1B12), 0.022f * s, Offset(0.6f * s, 0.43f * s))
            drawCircle(Color(0xFFFFFFFF), 0.007f * s, Offset(0.407f * s, 0.423f * s))
            drawCircle(Color(0xFFFFFFFF), 0.007f * s, Offset(0.607f * s, 0.423f * s))
        }
        2 -> {
            drawArc(Color(0xFF2B1B12), 200f, 140f, false, Offset(0.368f * s, 0.408f * s), Size(0.064f * s, 0.064f * s), style = Stroke(0.016f * s, cap = StrokeCap.Round))
            drawArc(Color(0xFF2B1B12), 200f, 140f, false, Offset(0.568f * s, 0.408f * s), Size(0.064f * s, 0.064f * s), style = Stroke(0.016f * s, cap = StrokeCap.Round))
        }
        3 -> {
            drawOval(Color(0xFFFFFFFF), Offset(0.355f * s, 0.38f * s), Size(0.08f * s, 0.09f * s))
            drawOval(Color(0xFFFFFFFF), Offset(0.565f * s, 0.38f * s), Size(0.08f * s, 0.09f * s))
            drawCircle(c.yeux, 0.03f * s, Offset(0.4f * s, 0.43f * s))
            drawCircle(c.yeux, 0.03f * s, Offset(0.61f * s, 0.43f * s))
            drawCircle(Color(0xFF1B1B1B), 0.015f * s, Offset(0.4f * s, 0.43f * s))
            drawCircle(Color(0xFF1B1B1B), 0.015f * s, Offset(0.61f * s, 0.43f * s))
            drawCircle(Color(0xFFFFFFFF), 0.008f * s, Offset(0.41f * s, 0.418f * s))
            drawCircle(Color(0xFFFFFFFF), 0.008f * s, Offset(0.62f * s, 0.418f * s))
            drawPath(Path().apply { moveTo(0.35f * s, 0.39f * s); lineTo(0.33f * s, 0.37f * s) }, Color(0xFF1B1B1B), style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.37f * s, 0.38f * s); lineTo(0.36f * s, 0.355f * s) }, Color(0xFF1B1B1B), style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.65f * s, 0.39f * s); lineTo(0.67f * s, 0.37f * s) }, Color(0xFF1B1B1B), style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.63f * s, 0.38f * s); lineTo(0.64f * s, 0.355f * s) }, Color(0xFF1B1B1B), style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
    }
}

fun DrawScope.dBouche(i: Int, c: Couleurs, s: Float) {
    when (i) {
        0 -> {
            drawPath(Path().apply { moveTo(0.43f * s, 0.57f * s); cubicTo(0.46f * s, 0.61f * s, 0.54f * s, 0.61f * s, 0.57f * s, 0.57f * s) }, Color(0xFF7A2E1F), style = Stroke(0.018f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        1 -> {
            drawPath(Path().apply { moveTo(0.42f * s, 0.555f * s); cubicTo(0.45f * s, 0.64f * s, 0.55f * s, 0.64f * s, 0.58f * s, 0.555f * s); close() }, Color(0xFF7A2E1F))
            drawPath(Path().apply { moveTo(0.455f * s, 0.6f * s); cubicTo(0.48f * s, 0.625f * s, 0.52f * s, 0.625f * s, 0.545f * s, 0.6f * s); close() }, Color(0xFFE57373))
        }
        2 -> {
            drawOval(Color(0xFF7A2E1F), Offset(0.475f * s, 0.56f * s), Size(0.05f * s, 0.045f * s))
        }
    }
}

fun DrawScope.dCheveuxArriere(i: Int, c: Couleurs, s: Float) {
    when (i) {
        0 -> {
        }
        1 -> {
        }
        2 -> {
            drawRoundRect(c.chev, Offset(0.24f * s, 0.2f * s), Size(0.52f * s, 0.48f * s), CornerRadius(0.12f * s))
        }
        3 -> {
            drawOval(c.chev, Offset(0.6f * s, 0.22f * s), Size(0.3f * s, 0.16f * s))
            drawOval(c.chev, Offset(0.72f * s, 0.3f * s), Size(0.16f * s, 0.36f * s))
            drawCircle(c.acc, 0.035f * s, Offset(0.66f * s, 0.27f * s))
        }
        4 -> {
            drawOval(c.chev, Offset(0.12f * s, 0.36f * s), Size(0.2f * s, 0.26f * s))
            drawOval(c.chev, Offset(0.68f * s, 0.36f * s), Size(0.2f * s, 0.26f * s))
            drawCircle(c.acc, 0.03f * s, Offset(0.27f * s, 0.38f * s))
            drawCircle(c.acc, 0.03f * s, Offset(0.73f * s, 0.38f * s))
        }
        5 -> {
            drawRoundRect(c.chev, Offset(0.22f * s, 0.2f * s), Size(0.56f * s, 0.66f * s), CornerRadius(0.14f * s))
        }
        6 -> {
            drawCircle(c.chev, 0.13f * s, Offset(0.32f * s, 0.28f * s))
            drawCircle(c.chev, 0.15f * s, Offset(0.5f * s, 0.2f * s))
            drawCircle(c.chev, 0.13f * s, Offset(0.68f * s, 0.28f * s))
            drawCircle(c.chev, 0.11f * s, Offset(0.26f * s, 0.45f * s))
            drawCircle(c.chev, 0.11f * s, Offset(0.74f * s, 0.45f * s))
        }
        7 -> {
            drawCircle(c.chev, 0.1f * s, Offset(0.5f * s, 0.13f * s))
        }
        8 -> {
            drawRoundRect(c.chev, Offset(0.25f * s, 0.25f * s), Size(0.5f * s, 0.3f * s), CornerRadius(0.1f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.27f * s, 0.6f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.27f * s, 0.68f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.27f * s, 0.76f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.27f * s, 0.84f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.73f * s, 0.6f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.73f * s, 0.68f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.73f * s, 0.76f * s))
            drawCircle(c.chev, 0.045f * s, Offset(0.73f * s, 0.84f * s))
            drawCircle(c.acc, 0.03f * s, Offset(0.27f * s, 0.9f * s))
            drawCircle(c.acc, 0.03f * s, Offset(0.73f * s, 0.9f * s))
        }
        9 -> {
        }
        10 -> {
            drawRoundRect(c.chev, Offset(0.25f * s, 0.2f * s), Size(0.5f * s, 0.36f * s), CornerRadius(0.12f * s))
        }
    }
}

fun DrawScope.dCheveuxAvant(i: Int, c: Couleurs, s: Float) {
    when (i) {
        0 -> {
            drawPath(Path().apply { moveTo(0.27f * s, 0.36f * s); cubicTo(0.26f * s, 0.14f * s, 0.74f * s, 0.14f * s, 0.73f * s, 0.36f * s); cubicTo(0.66f * s, 0.28f * s, 0.42f * s, 0.24f * s, 0.27f * s, 0.36f * s); close() }, c.chev)
        }
        1 -> {
            drawPath(Path().apply { moveTo(0.27f * s, 0.36f * s); lineTo(0.3f * s, 0.16f * s); lineTo(0.36f * s, 0.27f * s); lineTo(0.42f * s, 0.12f * s); lineTo(0.48f * s, 0.25f * s); lineTo(0.55f * s, 0.11f * s); lineTo(0.6f * s, 0.25f * s); lineTo(0.67f * s, 0.14f * s); lineTo(0.73f * s, 0.36f * s); cubicTo(0.62f * s, 0.27f * s, 0.4f * s, 0.27f * s, 0.27f * s, 0.36f * s); close() }, c.chev)
        }
        2 -> {
            drawPath(Path().apply { moveTo(0.26f * s, 0.42f * s); cubicTo(0.24f * s, 0.14f * s, 0.76f * s, 0.14f * s, 0.74f * s, 0.42f * s); lineTo(0.7f * s, 0.42f * s); cubicTo(0.68f * s, 0.33f * s, 0.32f * s, 0.33f * s, 0.3f * s, 0.42f * s); close() }, c.chev)
        }
        3 -> {
            drawPath(Path().apply { moveTo(0.27f * s, 0.36f * s); cubicTo(0.26f * s, 0.13f * s, 0.74f * s, 0.13f * s, 0.73f * s, 0.36f * s); cubicTo(0.6f * s, 0.25f * s, 0.4f * s, 0.25f * s, 0.27f * s, 0.36f * s); close() }, c.chev)
        }
        4 -> {
            drawPath(Path().apply { moveTo(0.27f * s, 0.38f * s); cubicTo(0.26f * s, 0.13f * s, 0.74f * s, 0.13f * s, 0.73f * s, 0.38f * s); cubicTo(0.62f * s, 0.27f * s, 0.38f * s, 0.27f * s, 0.27f * s, 0.38f * s); close() }, c.chev)
            drawPath(Path().apply { moveTo(0.5f * s, 0.16f * s); lineTo(0.5f * s, 0.29f * s) }, c.chev2, style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        5 -> {
            drawPath(Path().apply { moveTo(0.26f * s, 0.44f * s); cubicTo(0.24f * s, 0.13f * s, 0.76f * s, 0.13f * s, 0.74f * s, 0.44f * s); cubicTo(0.66f * s, 0.24f * s, 0.36f * s, 0.24f * s, 0.26f * s, 0.44f * s); close() }, c.chev)
        }
        6 -> {
            drawCircle(c.chev, 0.085f * s, Offset(0.36f * s, 0.24f * s))
            drawCircle(c.chev, 0.09f * s, Offset(0.5f * s, 0.2f * s))
            drawCircle(c.chev, 0.085f * s, Offset(0.64f * s, 0.24f * s))
            drawCircle(c.chev, 0.06f * s, Offset(0.29f * s, 0.33f * s))
            drawCircle(c.chev, 0.06f * s, Offset(0.71f * s, 0.33f * s))
        }
        7 -> {
            drawPath(Path().apply { moveTo(0.27f * s, 0.36f * s); cubicTo(0.26f * s, 0.15f * s, 0.74f * s, 0.15f * s, 0.73f * s, 0.36f * s); cubicTo(0.62f * s, 0.26f * s, 0.38f * s, 0.26f * s, 0.27f * s, 0.36f * s); close() }, c.chev)
            drawCircle(c.acc, 0.035f * s, Offset(0.5f * s, 0.12f * s))
        }
        8 -> {
            drawPath(Path().apply { moveTo(0.27f * s, 0.37f * s); cubicTo(0.26f * s, 0.14f * s, 0.74f * s, 0.14f * s, 0.73f * s, 0.37f * s); cubicTo(0.62f * s, 0.27f * s, 0.38f * s, 0.27f * s, 0.27f * s, 0.37f * s); close() }, c.chev)
        }
        9 -> {
            drawPath(Path().apply { moveTo(0.47f * s, 0.2f * s); cubicTo(0.44f * s, 0.12f * s, 0.56f * s, 0.1f * s, 0.55f * s, 0.17f * s); cubicTo(0.54f * s, 0.21f * s, 0.5f * s, 0.2f * s, 0.5f * s, 0.18f * s) }, c.chev, style = Stroke(0.02f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        10 -> {
            drawPath(Path().apply { moveTo(0.26f * s, 0.4f * s); cubicTo(0.24f * s, 0.13f * s, 0.76f * s, 0.13f * s, 0.74f * s, 0.4f * s); cubicTo(0.7f * s, 0.28f * s, 0.55f * s, 0.2f * s, 0.44f * s, 0.2f * s); cubicTo(0.38f * s, 0.26f * s, 0.3f * s, 0.3f * s, 0.26f * s, 0.4f * s); close() }, c.chev)
        }
    }
}

fun DrawScope.dHaut(i: Int, c: Couleurs, s: Float) {
    when (i) {
        0 -> {
            drawPath(Path().apply { moveTo(0.14f * s, 1.02f * s); cubicTo(0.16f * s, 0.82f * s, 0.3f * s, 0.77f * s, 0.5f * s, 0.77f * s); cubicTo(0.7f * s, 0.77f * s, 0.84f * s, 0.82f * s, 0.86f * s, 1.02f * s); close() }, c.haut)
            drawPath(Path().apply { moveTo(0.42f * s, 0.78f * s); cubicTo(0.45f * s, 0.83f * s, 0.55f * s, 0.83f * s, 0.58f * s, 0.78f * s) }, c.haut2, style = Stroke(0.018f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        1 -> {
            drawPath(Path().apply { moveTo(0.14f * s, 1.02f * s); cubicTo(0.16f * s, 0.82f * s, 0.3f * s, 0.77f * s, 0.5f * s, 0.77f * s); cubicTo(0.7f * s, 0.77f * s, 0.84f * s, 0.82f * s, 0.86f * s, 1.02f * s); close() }, c.haut)
            drawPath(Path().apply { moveTo(0.41f * s, 0.775f * s); lineTo(0.5f * s, 0.86f * s); lineTo(0.46f * s, 0.775f * s); close() }, Color(0xFFFFFFFF))
            drawPath(Path().apply { moveTo(0.59f * s, 0.775f * s); lineTo(0.5f * s, 0.86f * s); lineTo(0.54f * s, 0.775f * s); close() }, Color(0xFFFFFFFF))
            drawCircle(c.haut2, 0.012f * s, Offset(0.5f * s, 0.9f * s))
            drawCircle(c.haut2, 0.012f * s, Offset(0.5f * s, 0.96f * s))
        }
        2 -> {
            drawPath(Path().apply { moveTo(0.14f * s, 1.02f * s); cubicTo(0.16f * s, 0.82f * s, 0.3f * s, 0.77f * s, 0.5f * s, 0.77f * s); cubicTo(0.7f * s, 0.77f * s, 0.84f * s, 0.82f * s, 0.86f * s, 1.02f * s); close() }, c.haut)
            drawRoundRect(c.haut2, Offset(0.41f * s, 0.73f * s), Size(0.18f * s, 0.07f * s), CornerRadius(0.03f * s))
        }
        3 -> {
            drawPath(Path().apply { moveTo(0.14f * s, 1.02f * s); cubicTo(0.16f * s, 0.82f * s, 0.3f * s, 0.77f * s, 0.5f * s, 0.77f * s); cubicTo(0.7f * s, 0.77f * s, 0.84f * s, 0.82f * s, 0.86f * s, 1.02f * s); close() }, Color(0xFFFFFFFF))
            drawRoundRect(c.haut, Offset(0.3f * s, 0.86f * s), Size(0.4f * s, 0.2f * s), CornerRadius(0.03f * s))
            drawRoundRect(c.haut, Offset(0.31f * s, 0.78f * s), Size(0.06f * s, 0.12f * s), CornerRadius(0.02f * s))
            drawRoundRect(c.haut, Offset(0.63f * s, 0.78f * s), Size(0.06f * s, 0.12f * s), CornerRadius(0.02f * s))
            drawCircle(c.acc, 0.014f * s, Offset(0.34f * s, 0.88f * s))
            drawCircle(c.acc, 0.014f * s, Offset(0.66f * s, 0.88f * s))
        }
        4 -> {
            drawOval(c.haut2, Offset(0.3f * s, 0.7f * s), Size(0.4f * s, 0.14f * s))
            drawPath(Path().apply { moveTo(0.14f * s, 1.02f * s); cubicTo(0.16f * s, 0.82f * s, 0.3f * s, 0.77f * s, 0.5f * s, 0.77f * s); cubicTo(0.7f * s, 0.77f * s, 0.84f * s, 0.82f * s, 0.86f * s, 1.02f * s); close() }, c.haut)
            drawPath(Path().apply { moveTo(0.44f * s, 0.8f * s); lineTo(0.43f * s, 0.92f * s) }, Color(0xFFFFFFFF), style = Stroke(0.01f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.56f * s, 0.8f * s); lineTo(0.57f * s, 0.92f * s) }, Color(0xFFFFFFFF), style = Stroke(0.01f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        5 -> {
            drawPath(Path().apply { moveTo(0.14f * s, 1.02f * s); cubicTo(0.16f * s, 0.82f * s, 0.3f * s, 0.77f * s, 0.5f * s, 0.77f * s); cubicTo(0.7f * s, 0.77f * s, 0.84f * s, 0.82f * s, 0.86f * s, 1.02f * s); close() }, c.haut)
            drawOval(Color(0xFFFFFFFF), Offset(0.38f * s, 0.75f * s), Size(0.12f * s, 0.07f * s))
            drawOval(Color(0xFFFFFFFF), Offset(0.5f * s, 0.75f * s), Size(0.12f * s, 0.07f * s))
        }
    }
}

fun DrawScope.dAccessoire(i: Int, c: Couleurs, s: Float) {
    when (i) {
        0 -> {
        }
        1 -> {
            drawArc(Color(0xFF3E2723), 0f, 360f, false, Offset(0.34f * s, 0.37f * s), Size(0.12f * s, 0.12f * s), style = Stroke(0.014f * s, cap = StrokeCap.Round))
            drawArc(Color(0xFF3E2723), 0f, 360f, false, Offset(0.54f * s, 0.37f * s), Size(0.12f * s, 0.12f * s), style = Stroke(0.014f * s, cap = StrokeCap.Round))
            drawPath(Path().apply { moveTo(0.46f * s, 0.43f * s); lineTo(0.54f * s, 0.43f * s) }, Color(0xFF3E2723), style = Stroke(0.014f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        2 -> {
            drawPath(Path().apply { moveTo(0.66f * s, 0.2f * s); lineTo(0.6f * s, 0.14f * s); lineTo(0.6f * s, 0.27f * s); close() }, c.acc)
            drawPath(Path().apply { moveTo(0.66f * s, 0.2f * s); lineTo(0.73f * s, 0.13f * s); lineTo(0.73f * s, 0.27f * s); close() }, c.acc)
            drawCircle(c.acc2, 0.022f * s, Offset(0.665f * s, 0.2f * s))
        }
        3 -> {
            drawPath(Path().apply { moveTo(0.26f * s, 0.33f * s); cubicTo(0.26f * s, 0.1f * s, 0.74f * s, 0.1f * s, 0.74f * s, 0.33f * s); close() }, c.acc)
            drawRoundRect(c.acc2, Offset(0.48f * s, 0.27f * s), Size(0.34f * s, 0.07f * s), CornerRadius(0.035f * s))
            drawCircle(c.acc2, 0.018f * s, Offset(0.5f * s, 0.13f * s))
        }
        4 -> {
            drawPath(Path().apply { moveTo(0.28f * s, 0.3f * s); cubicTo(0.33f * s, 0.16f * s, 0.67f * s, 0.16f * s, 0.72f * s, 0.3f * s) }, c.acc, style = Stroke(0.035f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        5 -> {
            drawCircle(c.acc, 0.018f * s, Offset(0.28f * s, 0.53f * s))
            drawCircle(c.acc, 0.018f * s, Offset(0.72f * s, 0.53f * s))
        }
        6 -> {
            drawPath(Path().apply { moveTo(0.25f * s, 0.35f * s); cubicTo(0.24f * s, 0.07f * s, 0.76f * s, 0.07f * s, 0.75f * s, 0.35f * s); close() }, c.acc)
            drawRoundRect(c.acc2, Offset(0.23f * s, 0.3f * s), Size(0.54f * s, 0.08f * s), CornerRadius(0.03f * s))
            drawCircle(c.acc2, 0.04f * s, Offset(0.5f * s, 0.09f * s))
        }
        7 -> {
            drawCircle(c.acc, 0.025f * s, Offset(0.33f * s, 0.22f * s))
            drawCircle(c.acc, 0.025f * s, Offset(0.36f * s, 0.19f * s))
            drawCircle(c.acc, 0.025f * s, Offset(0.36f * s, 0.25f * s))
            drawCircle(c.acc, 0.025f * s, Offset(0.39f * s, 0.22f * s))
            drawCircle(Color(0xFFFFEB3B), 0.018f * s, Offset(0.36f * s, 0.22f * s))
        }
    }
}

fun DrawScope.dAnimal(i: Int, c: Couleurs, s: Float) {
    when (i) {
        0 -> {
            drawOval(c.ani, Offset(0.2f * s, 0.55f * s), Size(0.6f * s, 0.4f * s))
            drawOval(c.ani, Offset(0.22f * s, 0.2f * s), Size(0.56f * s, 0.48f * s))
            drawOval(c.ani2, Offset(0.13f * s, 0.22f * s), Size(0.17f * s, 0.34f * s))
            drawOval(c.ani2, Offset(0.7f * s, 0.22f * s), Size(0.17f * s, 0.34f * s))
            drawCircle(Color(0xFF1B1B1B), 0.035f * s, Offset(0.4f * s, 0.4f * s))
            drawCircle(Color(0xFF1B1B1B), 0.035f * s, Offset(0.6f * s, 0.4f * s))
            drawCircle(Color(0xFFFFFFFF), 0.01f * s, Offset(0.41f * s, 0.39f * s))
            drawCircle(Color(0xFFFFFFFF), 0.01f * s, Offset(0.61f * s, 0.39f * s))
            drawOval(Color(0xFFFFF3E0), Offset(0.38f * s, 0.47f * s), Size(0.24f * s, 0.17f * s))
            drawOval(Color(0xFF3E2723), Offset(0.45f * s, 0.47f * s), Size(0.1f * s, 0.07f * s))
            drawPath(Path().apply { moveTo(0.5f * s, 0.55f * s); lineTo(0.5f * s, 0.59f * s) }, Color(0xFF3E2723), style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.44f * s, 0.59f * s); cubicTo(0.47f * s, 0.62f * s, 0.53f * s, 0.62f * s, 0.56f * s, 0.59f * s) }, Color(0xFF3E2723), style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawRoundRect(Color(0xFFE53935), Offset(0.42f * s, 0.62f * s), Size(0.16f * s, 0.05f * s), CornerRadius(0.02f * s))
        }
        1 -> {
            drawOval(c.ani, Offset(0.22f * s, 0.55f * s), Size(0.56f * s, 0.4f * s))
            drawPath(Path().apply { moveTo(0.24f * s, 0.35f * s); lineTo(0.27f * s, 0.08f * s); lineTo(0.42f * s, 0.24f * s); close() }, c.ani)
            drawPath(Path().apply { moveTo(0.76f * s, 0.35f * s); lineTo(0.73f * s, 0.08f * s); lineTo(0.58f * s, 0.24f * s); close() }, c.ani)
            drawOval(c.ani, Offset(0.22f * s, 0.18f * s), Size(0.56f * s, 0.48f * s))
            drawPath(Path().apply { moveTo(0.29f * s, 0.3f * s); lineTo(0.3f * s, 0.16f * s); lineTo(0.38f * s, 0.25f * s); close() }, Color(0xFFF8BBD0))
            drawPath(Path().apply { moveTo(0.71f * s, 0.3f * s); lineTo(0.7f * s, 0.16f * s); lineTo(0.62f * s, 0.25f * s); close() }, Color(0xFFF8BBD0))
            drawOval(Color(0xFF9CCC65), Offset(0.35f * s, 0.36f * s), Size(0.08f * s, 0.1f * s))
            drawOval(Color(0xFF9CCC65), Offset(0.57f * s, 0.36f * s), Size(0.08f * s, 0.1f * s))
            drawOval(Color(0xFF1B1B1B), Offset(0.38f * s, 0.37f * s), Size(0.02f * s, 0.08f * s))
            drawOval(Color(0xFF1B1B1B), Offset(0.6f * s, 0.37f * s), Size(0.02f * s, 0.08f * s))
            drawPath(Path().apply { moveTo(0.47f * s, 0.5f * s); lineTo(0.53f * s, 0.5f * s); lineTo(0.5f * s, 0.53f * s); close() }, Color(0xFFF48FB1))
            drawPath(Path().apply { moveTo(0.5f * s, 0.53f * s); cubicTo(0.48f * s, 0.57f * s, 0.45f * s, 0.57f * s, 0.44f * s, 0.55f * s) }, Color(0xFF3E2723), style = Stroke(0.01f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.5f * s, 0.53f * s); cubicTo(0.52f * s, 0.57f * s, 0.55f * s, 0.57f * s, 0.56f * s, 0.55f * s) }, Color(0xFF3E2723), style = Stroke(0.01f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.3f * s, 0.5f * s); lineTo(0.16f * s, 0.47f * s) }, Color(0xFF3E2723), style = Stroke(0.006f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.3f * s, 0.53f * s); lineTo(0.16f * s, 0.55f * s) }, Color(0xFF3E2723), style = Stroke(0.006f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.7f * s, 0.5f * s); lineTo(0.84f * s, 0.47f * s) }, Color(0xFF3E2723), style = Stroke(0.006f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.7f * s, 0.53f * s); lineTo(0.84f * s, 0.55f * s) }, Color(0xFF3E2723), style = Stroke(0.006f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        2 -> {
            drawOval(c.ani, Offset(0.3f * s, 0.03f * s), Size(0.13f * s, 0.36f * s))
            drawOval(c.ani, Offset(0.57f * s, 0.03f * s), Size(0.13f * s, 0.36f * s))
            drawOval(Color(0xFFF8BBD0), Offset(0.33f * s, 0.07f * s), Size(0.07f * s, 0.27f * s))
            drawOval(Color(0xFFF8BBD0), Offset(0.6f * s, 0.07f * s), Size(0.07f * s, 0.27f * s))
            drawOval(c.ani, Offset(0.24f * s, 0.55f * s), Size(0.52f * s, 0.4f * s))
            drawOval(c.ani, Offset(0.25f * s, 0.24f * s), Size(0.5f * s, 0.44f * s))
            drawCircle(Color(0xFF1B1B1B), 0.03f * s, Offset(0.4f * s, 0.43f * s))
            drawCircle(Color(0xFF1B1B1B), 0.03f * s, Offset(0.6f * s, 0.43f * s))
            drawCircle(Color(0xFFFFFFFF), 0.009f * s, Offset(0.41f * s, 0.42f * s))
            drawCircle(Color(0xFFFFFFFF), 0.009f * s, Offset(0.61f * s, 0.42f * s))
            drawOval(Color(0xFFF48FB1), Offset(0.47f * s, 0.51f * s), Size(0.06f * s, 0.04f * s))
            drawRoundRect(Color(0xFFFFFFFF), Offset(0.46f * s, 0.57f * s), Size(0.08f * s, 0.06f * s), CornerRadius(0.01f * s))
        }
        3 -> {
            drawOval(c.ani, Offset(0.15f * s, 0.3f * s), Size(0.7f * s, 0.62f * s))
            drawCircle(c.ani2, 0.07f * s, Offset(0.28f * s, 0.3f * s))
            drawCircle(c.ani2, 0.07f * s, Offset(0.72f * s, 0.3f * s))
            drawOval(Color(0xFFFFF3E0), Offset(0.3f * s, 0.55f * s), Size(0.4f * s, 0.35f * s))
            drawCircle(Color(0xFF1B1B1B), 0.03f * s, Offset(0.4f * s, 0.5f * s))
            drawCircle(Color(0xFF1B1B1B), 0.03f * s, Offset(0.6f * s, 0.5f * s))
            drawCircle(Color(0xFFFFFFFF), 0.009f * s, Offset(0.41f * s, 0.49f * s))
            drawCircle(Color(0xFFFFFFFF), 0.009f * s, Offset(0.61f * s, 0.49f * s))
            drawCircle(Color(0xFFF48FB1), 0.02f * s, Offset(0.5f * s, 0.58f * s))
            drawOval(Color(0xFFF8BBD0), Offset(0.24f * s, 0.58f * s), Size(0.1f * s, 0.07f * s))
            drawOval(Color(0xFFF8BBD0), Offset(0.66f * s, 0.58f * s), Size(0.1f * s, 0.07f * s))
        }
        4 -> {
            drawOval(c.ani, Offset(0.15f * s, 0.3f * s), Size(0.58f * s, 0.42f * s))
            drawPath(Path().apply { moveTo(0.68f * s, 0.51f * s); lineTo(0.92f * s, 0.3f * s); lineTo(0.92f * s, 0.72f * s); close() }, c.ani2)
            drawPath(Path().apply { moveTo(0.36f * s, 0.31f * s); lineTo(0.48f * s, 0.16f * s); lineTo(0.56f * s, 0.32f * s); close() }, c.ani2)
            drawCircle(Color(0xFFFFFFFF), 0.05f * s, Offset(0.3f * s, 0.46f * s))
            drawCircle(Color(0xFF1B1B1B), 0.025f * s, Offset(0.3f * s, 0.46f * s))
            drawPath(Path().apply { moveTo(0.2f * s, 0.58f * s); cubicTo(0.24f * s, 0.62f * s, 0.28f * s, 0.62f * s, 0.3f * s, 0.58f * s) }, Color(0xFF3E2723), style = Stroke(0.012f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawCircle(Color(0xFFB3E5FC), 0.03f * s, Offset(0.12f * s, 0.2f * s))
            drawCircle(Color(0xFFB3E5FC), 0.02f * s, Offset(0.08f * s, 0.1f * s))
        }
        5 -> {
            drawOval(c.ani, Offset(0.25f * s, 0.62f * s), Size(0.5f * s, 0.36f * s))
            drawPath(Path().apply { moveTo(0.3f * s, 0.2f * s); lineTo(0.33f * s, 0.04f * s); lineTo(0.41f * s, 0.17f * s); close() }, c.ani)
            drawPath(Path().apply { moveTo(0.7f * s, 0.2f * s); lineTo(0.67f * s, 0.04f * s); lineTo(0.59f * s, 0.17f * s); close() }, c.ani)
            drawOval(c.ani, Offset(0.3f * s, 0.1f * s), Size(0.4f * s, 0.66f * s))
            drawOval(c.ani2, Offset(0.33f * s, 0.52f * s), Size(0.34f * s, 0.26f * s))
            drawCircle(Color(0xFF3E2723), 0.022f * s, Offset(0.43f * s, 0.66f * s))
            drawCircle(Color(0xFF3E2723), 0.022f * s, Offset(0.57f * s, 0.66f * s))
            drawCircle(Color(0xFF1B1B1B), 0.032f * s, Offset(0.37f * s, 0.34f * s))
            drawCircle(Color(0xFF1B1B1B), 0.032f * s, Offset(0.63f * s, 0.34f * s))
            drawCircle(Color(0xFFFFFFFF), 0.01f * s, Offset(0.375f * s, 0.33f * s))
            drawCircle(Color(0xFFFFFFFF), 0.01f * s, Offset(0.635f * s, 0.33f * s))
            drawPath(Path().apply { moveTo(0.42f * s, 0.12f * s); cubicTo(0.46f * s, 0.02f * s, 0.54f * s, 0.02f * s, 0.58f * s, 0.12f * s); cubicTo(0.56f * s, 0.2f * s, 0.44f * s, 0.2f * s, 0.42f * s, 0.12f * s); close() }, c.crin)
            drawPath(Path().apply { moveTo(0.47f * s, 0.16f * s); lineTo(0.5f * s, 0.27f * s); lineTo(0.53f * s, 0.16f * s) }, c.crin, style = Stroke(0.03f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.47f * s, 0.22f * s); lineTo(0.53f * s, 0.22f * s) }, Color(0xFFFFFFFF), style = Stroke(0.025f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        6 -> {
            drawOval(Color(0xFF9CCC65), Offset(0.08f * s, 0.45f * s), Size(0.26f * s, 0.24f * s))
            drawOval(c.ani, Offset(0.18f * s, 0.35f * s), Size(0.66f * s, 0.46f * s))
            drawPath(Path().apply { moveTo(0.3f * s, 0.58f * s); lineTo(0.72f * s, 0.58f * s) }, c.ani2, style = Stroke(0.02f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.4f * s, 0.4f * s); lineTo(0.4f * s, 0.75f * s) }, c.ani2, style = Stroke(0.02f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.6f * s, 0.4f * s); lineTo(0.6f * s, 0.75f * s) }, c.ani2, style = Stroke(0.02f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawOval(Color(0xFF9CCC65), Offset(0.22f * s, 0.72f * s), Size(0.12f * s, 0.14f * s))
            drawOval(Color(0xFF9CCC65), Offset(0.64f * s, 0.72f * s), Size(0.12f * s, 0.14f * s))
            drawCircle(Color(0xFF1B1B1B), 0.025f * s, Offset(0.16f * s, 0.53f * s))
            drawCircle(Color(0xFFFFFFFF), 0.008f * s, Offset(0.165f * s, 0.52f * s))
        }
        7 -> {
            drawOval(c.ani, Offset(0.25f * s, 0.25f * s), Size(0.5f * s, 0.55f * s))
            drawOval(c.ani2, Offset(0.28f * s, 0.5f * s), Size(0.3f * s, 0.25f * s))
            drawCircle(Color(0xFF1B1B1B), 0.035f * s, Offset(0.42f * s, 0.4f * s))
            drawCircle(Color(0xFFFFFFFF), 0.01f * s, Offset(0.43f * s, 0.39f * s))
            drawPath(Path().apply { moveTo(0.6f * s, 0.38f * s); lineTo(0.78f * s, 0.44f * s); lineTo(0.6f * s, 0.5f * s); close() }, Color(0xFFFFB300))
            drawPath(Path().apply { moveTo(0.4f * s, 0.8f * s); lineTo(0.38f * s, 0.92f * s) }, Color(0xFFFFB300), style = Stroke(0.015f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.55f * s, 0.8f * s); lineTo(0.57f * s, 0.92f * s) }, Color(0xFFFFB300), style = Stroke(0.015f * s, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(Path().apply { moveTo(0.42f * s, 0.25f * s); lineTo(0.46f * s, 0.14f * s); lineTo(0.5f * s, 0.25f * s); close() }, c.ani2)
        }
    }
}
