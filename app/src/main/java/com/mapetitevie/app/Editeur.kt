package com.mapetitevie.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mapetitevie.moteur.*
import kotlin.random.Random

val PrenomsFilles = listOf("Léa", "Chloé", "Jade", "Inès", "Manon", "Camille", "Zoé", "Louise", "Alice", "Lina", "Rose", "Anna", "Mila", "Julia", "Lou", "Ambre", "Nina", "Sarah", "Emma", "Margot")
val PrenomsGarcons = listOf("Léo", "Hugo", "Nathan", "Lucas", "Tom", "Gabriel", "Noah", "Arthur", "Louis", "Jules", "Adam", "Raphaël", "Paul", "Sacha", "Gabin", "Malo", "Nino", "Ethan", "Théo", "Victor")
val PrenomsAdultesF = listOf("Sophie", "Claire", "Isabelle", "Nathalie", "Céline", "Aurélie", "Julie", "Sandrine", "Mme Martin", "Mme Petit")
val PrenomsAdultesG = listOf("Nicolas", "Julien", "Thomas", "Pierre", "Sébastien", "Olivier", "Laurent", "Marc", "M. Durand", "M. Bernard")
val PrenomsAnciens = listOf("Jeanne", "Simone", "Odette", "Josette", "Marcel", "René", "André", "Jacques", "Colette", "Gilbert")

fun prenomAuHasard(role: Role, fille: Boolean, r: Random = Random): String = when (role) {
    Role.PAPI -> PrenomsAnciens.filter { if (fille) it in listOf("Jeanne", "Simone", "Odette", "Josette", "Colette") else it !in listOf("Jeanne", "Simone", "Odette", "Josette", "Colette") }.random(r)
    Role.PARENT, Role.TONTON, Role.VOISIN -> (if (fille) PrenomsAdultesF else PrenomsAdultesG).filter { !it.startsWith("M") || it.startsWith("Ma") }.random(r)
    Role.PROF -> (if (fille) listOf("Mme Martin", "Mme Petit", "Mme Leroy", "Mme Moreau", "Mme Fournier") else listOf("M. Durand", "M. Bernard", "M. Lefebvre", "M. Roux", "M. Girard")).random(r)
    else -> (if (fille) PrenomsFilles else PrenomsGarcons).random(r)
}

fun apparenceAuHasard(fille: Boolean, r: Random = Random): Apparence {
    val peau = r.nextInt(Palettes.peau.size)
    return Apparence(
        fille = fille, peau = peau,
        coiffure = if (fille) listOf(2, 3, 4, 5, 6, 7, 8).random(r) else listOf(0, 1, 6, 10).random(r),
        couleurCheveux = if (peau >= 5) r.nextInt(3) else r.nextInt(7),
        yeux = r.nextInt(NB_YEUX), couleurYeux = r.nextInt(Palettes.yeux.size), bouche = r.nextInt(NB_BOUCHES),
        haut = if (fille) r.nextInt(NomsHaut.size) else listOf(0, 1, 2, 4).random(r),
        couleurHaut = r.nextInt(Palettes.habits.size),
        accessoire = if (r.nextInt(100) < 40) 0 else if (fille) listOf(1, 2, 4, 5, 7).random(r) else listOf(1, 3, 6).random(r),
        couleurAccessoire = r.nextInt(Palettes.accessoires.size),
    )
}

/** Âge auquel on montre ce personnage dans l'éditeur. */
fun ageApercu(role: Role, ecart: Int, monAge: Int) = when (role) {
    Role.MOI -> 8
    else -> maxOf(0, monAge + ecart).let { if (it == 0 && role == Role.PETIT_FRERE) 0 else it }.coerceAtLeast(if (role == Role.PETIT_FRERE) 0 else 1)
}

private enum class Onglet(val nom: String, val emoji: String) {
    PEAU("Peau", "🎨"), CHEVEUX("Cheveux", "💇"), YEUX("Visage", "👀"), HABITS("Habits", "👕"), ACC("Accessoires", "🎀"), CARACTERE("Caractère", "💖")
}

/**
 * Éditeur de personnage : on choisit tout et on voit le dessin changer.
 * [titre] par exemple «Crée Maman». [libre] = on peut choisir fille/garçon.
 */
@Composable
fun Editeur(
    titre: String,
    role: Role,
    ageVu: Int,
    depart: Perso?,
    libre: Boolean = true,
    filleParDefaut: Boolean = Random.nextBoolean(),
    onValider: (Perso) -> Unit,
    onAnnuler: (() -> Unit)? = null,
) {
    var ap by remember { mutableStateOf(depart?.ap ?: apparenceAuHasard(filleParDefaut)) }
    var prenom by remember { mutableStateOf(depart?.prenom ?: prenomAuHasard(role, ap.fille)) }
    var traits by remember { mutableStateOf(depart?.traits ?: listOf(Trait.entries.random())) }
    var onglet by remember { mutableStateOf(Onglet.PEAU) }
    var ageAffiche by remember { mutableIntStateOf(ageVu) }

    Column(Modifier.fillMaxSize().background(Fond).systemBarsPadding().imePadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(titre, fontSize = 22.sp, fontWeight = FontWeight.Black, color = Violet, modifier = Modifier.weight(1f))
            if (onAnnuler != null) TextButton(onClick = onAnnuler) { Text("Retour") }
        }
        // ---- le dessin ----
        Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
            Box(Modifier.size(190.dp).background(Color.White, CircleShape).border(4.dp, Rose, CircleShape).padding(8.dp)) {
                Portrait(ap, ageAffiche, Modifier.fillMaxSize())
            }
            Column(Modifier.align(Alignment.CenterEnd).padding(end = 10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                for ((nom, a) in listOf("👶" to 1, "🧒" to 8, "🧑" to 15, "👩" to 30, "👵" to 70)) {
                    val sel = groupeAge(ageAffiche) == groupeAge(a)
                    Text(nom, fontSize = 18.sp, modifier = Modifier.background(if (sel) Jaune else Color.White, CircleShape).clickable { ageAffiche = a }.padding(5.dp))
                }
            }
        }
        // ---- prénom et hasard ----
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(prenom, { prenom = it.take(18) }, label = { Text("Prénom") }, singleLine = true, modifier = Modifier.weight(1f))
            Button(onClick = {
                val f = if (libre) Random.nextBoolean() else ap.fille
                ap = apparenceAuHasard(f); prenom = prenomAuHasard(role, f); traits = Trait.entries.shuffled().take(2)
            }, colors = ButtonDefaults.buttonColors(containerColor = Jaune, contentColor = Color.Black)) { Text("🎲 Au hasard") }
        }
        if (libre) Row(Modifier.padding(horizontal = 12.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for ((f, nom) in listOf(true to role.fem, false to role.masc)) {
                val sel = ap.fille == f
                FilterChip(selected = sel, onClick = { if (!sel) { ap = ap.copy(fille = f); if (role != Role.MOI || prenom in PrenomsFilles + PrenomsGarcons) prenom = prenomAuHasard(role, f) } },
                    label = { Text(if (role == Role.MOI) (if (f) "Fille" else "Garçon") else nom, fontSize = 16.sp) })
            }
        }
        // ---- onglets ----
        ScrollableTabRow(selectedTabIndex = onglet.ordinal, edgePadding = 8.dp, containerColor = Color.Transparent) {
            for (o in Onglet.entries) Tab(selected = onglet == o, onClick = { onglet = o }, text = { Text("${o.emoji} ${o.nom}") })
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            when (onglet) {
                Onglet.PEAU -> Nuancier("Couleur de peau", Palettes.peau.map { it.first }, ap.peau) { ap = ap.copy(peau = it) }
                Onglet.CHEVEUX -> {
                    Titre("Coiffure")
                    Choix(NomsCoiffure.indices.filter { it != 9 }, ap.coiffure, { ap = ap.copy(coiffure = it) }) { i -> Portrait(ap.copy(coiffure = i, accessoire = 0), 20, Modifier.fillMaxSize()) }
                    Nuancier("Couleur des cheveux", Palettes.cheveux.map { it.first }, ap.couleurCheveux) { ap = ap.copy(couleurCheveux = it) }
                }
                Onglet.YEUX -> {
                    Titre("Les yeux")
                    Choix((0 until NB_YEUX).toList(), ap.yeux, { ap = ap.copy(yeux = it) }) { i -> Portrait(ap.copy(yeux = i), 20, Modifier.fillMaxSize()) }
                    Nuancier("Couleur des yeux", Palettes.yeux, ap.couleurYeux) { ap = ap.copy(couleurYeux = it) }
                    Titre("La bouche")
                    Choix((0 until NB_BOUCHES).toList(), ap.bouche, { ap = ap.copy(bouche = it) }) { i -> Portrait(ap.copy(bouche = i), 20, Modifier.fillMaxSize()) }
                }
                Onglet.HABITS -> {
                    Titre("Les habits")
                    Choix(NomsHaut.indices.toList(), ap.haut, { ap = ap.copy(haut = it) }) { i -> Portrait(ap.copy(haut = i), 20, Modifier.fillMaxSize()) }
                    Nuancier("Couleur", Palettes.habits.map { it.first }, ap.couleurHaut) { ap = ap.copy(couleurHaut = it) }
                }
                Onglet.ACC -> {
                    Titre("Accessoire")
                    Choix(NomsAccessoire.indices.toList(), ap.accessoire, { ap = ap.copy(accessoire = it) }) { i -> Portrait(ap.copy(accessoire = i), 20, Modifier.fillMaxSize()) }
                    Nuancier("Couleur", Palettes.accessoires.map { it.first }, ap.couleurAccessoire) { ap = ap.copy(couleurAccessoire = it) }
                }
                Onglet.CARACTERE -> {
                    Titre("Son caractère (2 au maximum)")
                    @OptIn(ExperimentalLayoutApi::class)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (t in Trait.entries) {
                            val sel = t in traits
                            FilterChip(selected = sel, onClick = {
                                traits = if (sel) traits - t else (traits + t).takeLast(2)
                            }, label = { Text("${t.emoji} ${t.nom(ap.fille)}", fontSize = 16.sp) })
                        }
                    }
                }
            }
        }
        Button(
            onClick = { onValider(Perso(depart?.id ?: 0, prenom.trim().ifEmpty { prenomAuHasard(role, ap.fille) }, role, ap, traits, depart?.ecart ?: role.ecart)) },
            modifier = Modifier.fillMaxWidth().padding(12.dp).height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Violet),
            shape = RoundedCornerShape(28.dp),
        ) { Text("✔ C'est parfait !", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
    }
}

@Composable
private fun Titre(t: String) = Text(t, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Violet)

@Composable
private fun Nuancier(titre: String, couleurs: List<Color>, choisi: Int, onChoix: (Int) -> Unit) {
    Titre(titre)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(couleurs.size) { i ->
            Box(
                Modifier.size(46.dp).background(couleurs[i], CircleShape)
                    .border(if (i == choisi) 4.dp else 1.dp, if (i == choisi) Violet else Color(0x33000000), CircleShape)
                    .clickable { onChoix(i) },
            )
        }
    }
}

/** Une rangée de vignettes dessinées. */
@Composable
private fun Choix(indices: List<Int>, choisi: Int, onChoix: (Int) -> Unit, taille: Dp = 74.dp, vignette: @Composable (Int) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(indices) { i ->
            Box(
                Modifier.size(taille).background(Color.White, RoundedCornerShape(16.dp))
                    .border(if (i == choisi) 4.dp else 1.dp, if (i == choisi) Violet else Color(0x22000000), RoundedCornerShape(16.dp))
                    .clickable { onChoix(i) }.padding(4.dp),
            ) { vignette(i) }
        }
    }
}

/** Choisir un animal : espèce, couleur, nom. */
@Composable
fun ChoixAnimal(titre: String, texte: String, onAdopter: (String, Int, Int) -> Unit, onNon: (() -> Unit)?) {
    var espece by remember { mutableIntStateOf(0) }
    var couleur by remember { mutableIntStateOf(0) }
    var nom by remember { mutableStateOf(listOf("Biscuit", "Caramel", "Pistache", "Noisette", "Plume", "Câlin", "Filou", "Moka").random()) }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(titre, fontSize = 22.sp, fontWeight = FontWeight.Black, color = Violet, textAlign = TextAlign.Center)
        Text(texte, fontSize = 17.sp, textAlign = TextAlign.Center)
        Box(Modifier.size(150.dp).background(Color.White, CircleShape).border(4.dp, Rose, CircleShape).padding(14.dp)) {
            DessinAnimal(espece, couleur, Modifier.fillMaxSize())
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(NomsAnimaux.size) { i ->
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { espece = i }) {
                    Box(Modifier.size(64.dp).background(Color.White, RoundedCornerShape(14.dp)).border(if (i == espece) 4.dp else 1.dp, if (i == espece) Violet else Color(0x22000000), RoundedCornerShape(14.dp)).padding(5.dp)) {
                        DessinAnimal(i, couleur, Modifier.fillMaxSize())
                    }
                    Text(NomsAnimaux[i], fontSize = 12.sp)
                }
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(Palettes.animaux.size) { i ->
                Box(Modifier.size(40.dp).background(Palettes.animaux[i].first, CircleShape).border(if (i == couleur) 4.dp else 1.dp, if (i == couleur) Violet else Color(0x33000000), CircleShape).clickable { couleur = i })
            }
        }
        OutlinedTextField(nom, { nom = it.take(16) }, label = { Text("Son nom") }, singleLine = true)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (onNon != null) OutlinedButton(onClick = onNon) { Text("Non merci") }
            Button(onClick = { onAdopter(nom.trim().ifEmpty { "Biscuit" }, espece, couleur) }, colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Text("🐾 Adopter !", fontSize = 18.sp) }
        }
    }
}
