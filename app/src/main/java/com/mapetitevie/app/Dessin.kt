package com.mapetitevie.app

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import com.mapetitevie.moteur.Apparence

class Couleurs(
    val peau: Color, val peau2: Color, val joue: Color,
    val chev: Color, val chev2: Color,
    val haut: Color, val haut2: Color,
    val yeux: Color, val acc: Color, val acc2: Color,
    val ani: Color = Color.Gray, val ani2: Color = Color.DarkGray, val crin: Color = Color(0xFF3E2723),
)

private fun c(h: Long) = Color(0xFF000000 or h)

object Palettes {
    /** peau, ombre, joues */
    val peau = listOf(
        Triple(c(0xFFE0BD), c(0xE0B894), c(0xF8BBD0)), Triple(c(0xF5D0B5), c(0xD9A98A), c(0xF8BBD0)),
        Triple(c(0xF1C27D), c(0xC99A5B), c(0xF4A6A0)), Triple(c(0xE0AC69), c(0xB9864A), c(0xF4A6A0)),
        Triple(c(0xC68642), c(0x9C6632), c(0xD9876F)), Triple(c(0xA86B3C), c(0x7D4C27), c(0xC77B58)),
        Triple(c(0x8D5524), c(0x6B3E1A), c(0xB0674A)), Triple(c(0x5C3A21), c(0x3E2716), c(0x8E4F3A)),
    )
    val cheveux = listOf(
        c(0x1B1B1B) to c(0x000000), c(0x3E2723) to c(0x1B0F08), c(0x6D4C41) to c(0x3E2723), c(0xA1887F) to c(0x6D4C41),
        c(0xD4A537) to c(0x9C7A1E), c(0xFDD835) to c(0xC6A700), c(0xE64A19) to c(0xBF360C), c(0xF06292) to c(0xC2185B),
        c(0x42A5F5) to c(0x1565C0), c(0x9575CD) to c(0x5E35B1),
    )
    val yeux = listOf(c(0x5D4037), c(0x8D6E63), c(0x2E7D32), c(0x1E88E5), c(0x757575), c(0x7E57C2))
    val habits = listOf(
        c(0xE53935) to c(0xB71C1C), c(0xEC407A) to c(0xAD1457), c(0xFF9800) to c(0xE65100), c(0xFFCA28) to c(0xFF8F00),
        c(0x66BB6A) to c(0x2E7D32), c(0x26C6DA) to c(0x00838F), c(0x42A5F5) to c(0x1565C0), c(0x3949AB) to c(0x1A237E),
        c(0xAB47BC) to c(0x6A1B9A), c(0xF5F5F5) to c(0xBDBDBD), c(0x757575) to c(0x424242), c(0x8D6E63) to c(0x4E342E),
    )
    val accessoires = listOf(
        c(0xE53935) to c(0xFFFFFF), c(0xF06292) to c(0xFFFFFF), c(0xFFEB3B) to c(0xF57F17), c(0x66BB6A) to c(0xFFFFFF),
        c(0x42A5F5) to c(0xFFFFFF), c(0xAB47BC) to c(0xFFFFFF), c(0xFFFFFF) to c(0xE53935), c(0x212121) to c(0xFFFFFF),
    )
    /** pelage, taches/oreilles, crinière */
    val animaux = listOf(
        Triple(c(0xC68642), c(0x8D5524), c(0x3E2723)), Triple(c(0xFF9800), c(0xE65100), c(0x6D4C41)),
        Triple(c(0xF5F5F5), c(0xBDBDBD), c(0x9E9E9E)), Triple(c(0x9E9E9E), c(0x616161), c(0x212121)),
        Triple(c(0x424242), c(0x212121), c(0x000000)), Triple(c(0xFFE0B2), c(0xFFB74D), c(0xA1887F)),
        Triple(c(0x795548), c(0x4E342E), c(0x1B1B1B)), Triple(c(0x4FC3F7), c(0x0288D1), c(0x01579B)),
    )
}

/** 0 bébé, 1 enfant, 2 ado, 3 adulte, 4 senior */
fun groupeAge(age: Int) = when { age < 3 -> 0; age < 13 -> 1; age < 18 -> 2; age < 60 -> 3; else -> 4 }
private val TETE = floatArrayOf(1.14f, 1.06f, 1.0f, 0.96f, 0.96f)
private val TETE_DY = floatArrayOf(0.06f, 0.03f, 0f, -0.01f, -0.01f)
private val CORPS = floatArrayOf(0.78f, 0.88f, 0.95f, 1f, 1f)

fun couleurs(ap: Apparence, age: Int): Couleurs {
    val p = Palettes.peau[ap.peau.mod(Palettes.peau.size)]
    var ch = Palettes.cheveux[ap.couleurCheveux.mod(Palettes.cheveux.size)]
    if (groupeAge(age) == 4) ch = c(0xE0E0E0) to c(0x9E9E9E)
    val h = Palettes.habits[ap.couleurHaut.mod(Palettes.habits.size)]
    val a = Palettes.accessoires[ap.couleurAccessoire.mod(Palettes.accessoires.size)]
    return Couleurs(p.first, p.second, p.third, ch.first, ch.second, h.first, h.second, Palettes.yeux[ap.couleurYeux.mod(Palettes.yeux.size)], a.first, a.second)
}

fun DrawScope.dessinerPortrait(ap: Apparence, age: Int, s: Float) {
    val g = groupeAge(age)
    val col = couleurs(ap, age)
    val coif = if (g == 0) 9 else ap.coiffure
    val acc = if (g > 0 || ap.accessoire == 2 || ap.accessoire == 6) ap.accessoire else 0
    val haut = if (g == 0) 0 else ap.haut
    val k = CORPS[g]
    val th = s * TETE[g]
    val tx = (s - th) / 2
    val ty = s * TETE_DY[g] + (s - th) * 0.44f
    translate(tx, ty) { dCheveuxArriere(coif, col, th) }
    translate(s * (1 - k) / 2, s * (1 - k)) { dHaut(haut, col, s * k); dCou(col, s * k) }
    translate(tx, ty) {
        dTete(col, th); dSourcils(col, th); dYeux(ap.yeux, col, th); dBouche(ap.bouche, col, th)
        if (g == 4) dRides(col, th)
        if (g == 0) dTetine(col, th)
        dCheveuxAvant(coif, col, th)
        dAccessoire(acc, col, th)
    }
}

@Composable
fun Portrait(ap: Apparence, age: Int, modifier: Modifier = Modifier) {
    Canvas(modifier.graphicsLayer()) {
        val s = minOf(size.width, size.height)
        translate((size.width - s) / 2, (size.height - s) / 2) { dessinerPortrait(ap, age, s) }
    }
}

@Composable
fun DessinAnimal(espece: Int, couleur: Int, modifier: Modifier = Modifier) {
    val t = Palettes.animaux[couleur.mod(Palettes.animaux.size)]
    val col = Couleurs(Color.White, Color.White, Color.White, Color.White, Color.White, Color.White, Color.White, Color.White, Color.White, Color.White, t.first, t.second, t.third)
    Canvas(modifier.graphicsLayer()) {
        val s = minOf(size.width, size.height)
        translate((size.width - s) / 2, (size.height - s) / 2) { dAnimal(espece, col, s) }
    }
}
