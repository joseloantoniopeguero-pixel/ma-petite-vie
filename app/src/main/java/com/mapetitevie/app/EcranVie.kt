package com.mapetitevie.app

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mapetitevie.moteur.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

private val CouleurStat = mapOf(
    Stat.BONHEUR to Color(0xFFFFC107), Stat.SANTE to Color(0xFFEF5350), Stat.INTELLIGENCE to Color(0xFF42A5F5),
    Stat.AMITIE to Color(0xFFEC407A), Stat.CREATIVITE to Color(0xFFAB47BC), Stat.SPORT to Color(0xFF66BB6A),
)

private enum class Panneau { RIEN, ACTIVITES, PROCHES, HISTOIRE }

@Composable
fun EcranVie(vie: Vie, onAccueil: () -> Unit) {
    val ctx = LocalContext.current
    val portee = rememberCoroutineScope()
    var tick by remember { mutableIntStateOf(0) }
    var panneau by remember { mutableStateOf(Panneau.RIEN) }
    var creation by remember { mutableStateOf<Moment.Creer?>(null) }
    var proche by remember { mutableStateOf<Any?>(null) }

    /** Après chaque changement : redessiner et sauvegarder. */
    fun change(action: () -> Unit) {
        action()
        tick++
        // on prépare le texte ici (sur le fil principal) et on l'écrit en arrière-plan
        val texte = json.encodeToString(Vie.serializer(), vie)
        portee.launch(Dispatchers.IO) { Sauvegarde.ecrire(ctx, vie.id, texte) }
    }
    tick // lecture pour redessiner

    val cr = creation
    if (cr != null) {
        Editeur(
            "Crée ${articleRole(cr.role)}", cr.role, ageApercu(cr.role, cr.ecart, vie.age), null,
            onAnnuler = { creation = null },
            onValider = { p -> change { Moteur.creer(vie, p.copy(ecart = if (cr.role == Role.PROF || cr.role == Role.AMI) cr.ecart else cr.ecart)) }; creation = null },
        )
        return
    }

    Column(Modifier.fillMaxSize().background(Fond).systemBarsPadding()) {
        EnTete(vie, onHistoire = { panneau = Panneau.HISTOIRE }, onAccueil = onAccueil)
        Stats(vie)
        Box(Modifier.weight(1f).fillMaxWidth().padding(horizontal = 12.dp), contentAlignment = Alignment.Center) {
            val m = vie.enAttente.firstOrNull()
            AnimatedContent(targetState = Triple(m, vie.enAttente.size, vie.age), transitionSpec = {
                (fadeIn() + scaleIn(spring(dampingRatio = 0.6f), initialScale = 0.85f)) togetherWith fadeOut()
            }, label = "moment") { (mm, _, _) ->
                if (mm != null) CarteMoment(vie, mm,
                    onOption = { i -> change { Moteur.repondre(vie, i) } },
                    onOk = { change { Moteur.ok(vie) } },
                    onCreer = { creation = mm as Moment.Creer },
                    onChoisir = { id -> change { Moteur.creer(vie, null, id) } },
                    onPasser = { change { Moteur.passer(vie) } },
                    onAdopter = { nom, e, c -> change { Moteur.adopter(vie, nom, e, c) } },
                )
                else Annee(vie, onActivites = { panneau = Panneau.ACTIVITES }, onProches = { panneau = Panneau.PROCHES },
                    onGrandir = { change { Moteur.grandir(vie) } })
            }
        }
    }

    when (panneau) {
        Panneau.ACTIVITES -> Feuille("Activités ${"⭐".repeat(vie.actions)}", { panneau = Panneau.RIEN }) {
            if (vie.actions == 0) Text("Tu n'as plus d'énergie cette année. Grandis d'un an pour en retrouver !", fontSize = 16.sp, modifier = Modifier.padding(8.dp))
            for (a in Moteur.activites(vie)) {
                val ok = vie.actions > 0
                Row(
                    Modifier.fillMaxWidth().background(if (ok) Color.White else Color(0xFFEEEEEE), RoundedCornerShape(16.dp))
                        .clickable(enabled = ok) { change { Moteur.faire(vie, a) }; panneau = Panneau.RIEN }.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(a.emoji, fontSize = 30.sp)
                    Spacer(Modifier.width(12.dp))
                    Text(a.nom, fontSize = 18.sp, modifier = Modifier.weight(1f))
                    if (a.prix > 0 && vie.age >= 18) Text("${a.prix} €", color = Color.Gray)
                }
            }
        }
        Panneau.PROCHES -> Feuille("Mes proches", { panneau = Panneau.RIEN }) {
            val groupes = listOf(
                "Ma famille" to vie.persos.filter { it.role.famille && it.age(vie.age) >= 0 },
                "Mes amis" to vie.persos.filter { it.role == Role.AMI },
                "Mes professeurs" to vie.persos.filter { it.role == Role.PROF },
            )
            for ((titre, liste) in groupes) if (liste.isNotEmpty()) {
                Text(titre, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Violet)
                for (p in liste) CartePerso(p, p.age(vie.age), "${vie.nomRole(p)} · ${ansTexte(p.age(vie.age))}", onClick = { proche = p }) { Coeurs(p.relation) }
            }
            if (vie.animaux.isNotEmpty()) {
                Text("Mes animaux", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Violet)
                for (a in vie.animaux) Row(
                    Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(20.dp)).clickable { proche = a }.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    DessinAnimal(a.espece, a.couleur, Modifier.size(56.dp))
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(a.nom, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text(NomsAnimaux.getOrElse(a.espece) { "" }, color = Color.Gray)
                    }
                    Coeurs(a.relation)
                }
            }
        }
        Panneau.HISTOIRE -> Histoire(vie) { panneau = Panneau.RIEN }
        Panneau.RIEN -> {}
    }

    // que faire avec quelqu'un ?
    when (val p = proche) {
        is Perso -> {
            val its = Moteur.interactions(vie, p)
            AlertDialog(
                onDismissRequest = { proche = null },
                icon = { Portrait(p.ap, p.age(vie.age), Modifier.size(90.dp)) },
                title = { Text("${p.prenom} — ${vie.nomRole(p)}", textAlign = TextAlign.Center) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        if (p.traits.isNotEmpty()) Text(p.traits.joinToString("  ") { "${it.emoji} ${it.nom(p.fille)}" }, color = Color.DarkGray)
                        if (its.isEmpty()) Text("Vous avez déjà passé beaucoup de temps ensemble cette année !")
                        for (i in its) Button(onClick = { change { Moteur.interagir(vie, p, i) }; proche = null; panneau = Panneau.RIEN }, modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Menthe, contentColor = Color.Black)) { Text("${i.emoji} ${i.nom}", fontSize = 17.sp) }
                    }
                },
                confirmButton = { TextButton(onClick = { proche = null }) { Text("Fermer") } },
            )
        }
        is Animal -> {
            val its = Moteur.interactions(vie, p)
            AlertDialog(
                onDismissRequest = { proche = null },
                icon = { DessinAnimal(p.espece, p.couleur, Modifier.size(90.dp)) },
                title = { Text(p.nom) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        if (its.isEmpty()) Text("${p.nom} est très content de toi cette année !")
                        for (i in its) Button(onClick = { change { Moteur.interagir(vie, p, i) }; proche = null; panneau = Panneau.RIEN }, modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Menthe, contentColor = Color.Black)) { Text("${i.emoji} ${i.nom}", fontSize = 17.sp) }
                    }
                },
                confirmButton = { TextButton(onClick = { proche = null }) { Text("Fermer") } },
            )
        }
    }
}

@Composable
private fun EnTete(vie: Vie, onHistoire: () -> Unit, onAccueil: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(78.dp).background(Color.White, CircleShape).border(3.dp, Rose, CircleShape).padding(4.dp)) {
            Portrait(vie.moi.ap, vie.age, Modifier.fillMaxSize())
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(vie.moi.prenom, fontSize = 24.sp, fontWeight = FontWeight.Black, color = Violet)
            Text("${ansTexte(vie.age)} · ${vie.etape.emoji} ${vie.etape.nom}", fontSize = 15.sp)
            val detail = classe(vie.age)?.let { "Classe : $it" } ?: vie.metier ?: if (vie.etudes == "longues") "Étudiant${if (vie.moi.fille) "e" else ""} à l'université" else if (vie.etudes == "courtes") "En école professionnelle" else null
            if (detail != null) Text(detail, fontSize = 13.sp, color = Color.Gray)
            if (vie.age >= 10) Text("💰 ${vie.argent} €", fontSize = 13.sp, color = Color.Gray)
        }
        Column(horizontalAlignment = Alignment.End) {
            TextButton(onClick = onHistoire) { Text("📖 Mon histoire", fontSize = 14.sp) }
            TextButton(onClick = onAccueil) { Text("🏠 Accueil", fontSize = 14.sp) }
        }
    }
}

@Composable
private fun Stats(vie: Vie) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp).background(Color.White, RoundedCornerShape(18.dp)).padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)) {
        for (ligne in Stat.entries.chunked(2)) Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            for (s in ligne) Column(Modifier.weight(1f)) {
                Text("${s.emoji} ${s.nom}", fontSize = 13.sp)
                val v by androidx.compose.animation.core.animateFloatAsState(vie.stat(s) / 100f, label = "stat")
                LinearProgressIndicator(progress = { v }, modifier = Modifier.fillMaxWidth().height(10.dp), color = CouleurStat[s] ?: Violet, trackColor = Color(0xFFEFEFEF), strokeCap = androidx.compose.ui.graphics.StrokeCap.Round)
            }
        }
    }
}

@Composable
private fun Coeurs(n: Int) {
    val plein = (n + 10) / 20
    Text("❤️".repeat(plein) + "🤍".repeat(5 - plein), fontSize = 12.sp)
}

/** L'année en cours, quand il n'y a rien à lire : activités, proches, grandir. */
@Composable
private fun Annee(vie: Vie, onActivites: () -> Unit, onProches: () -> Unit, onGrandir: () -> Unit) {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (vie.finie) {
            Text("🌈", fontSize = 70.sp)
            Text("Ta vie est une belle histoire !", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Violet, textAlign = TextAlign.Center)
            Text("Relis-la dans « Mon histoire », ou commence une nouvelle vie depuis l'accueil.", fontSize = 16.sp, textAlign = TextAlign.Center)
            return
        }
        Text("Que fais-tu cette année ?", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Violet)
        Text("Énergie : ${"⭐".repeat(vie.actions)}${"☆".repeat(maxOf(0, (if (vie.age < 3) 2 else Moteur.ACTIONS) - vie.actions))}", fontSize = 18.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            GrosBouton("🎨", "Activités", Ciel, Modifier.weight(1f), onActivites)
            GrosBouton("💞", "Mes proches", Rose, Modifier.weight(1f), onProches)
        }
        Button(onClick = onGrandir, modifier = Modifier.fillMaxWidth().height(76.dp), shape = RoundedCornerShape(38.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Violet)) {
            Text("🎂 Grandir d'un an", fontSize = 24.sp, fontWeight = FontWeight.Black)
        }
        if (vie.actions > 0) Text("Il te reste de l'énergie : profites-en avant de grandir !", fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center)
    }
}

@Composable
private fun GrosBouton(emoji: String, texte: String, couleur: Color, modifier: Modifier, onClick: () -> Unit) {
    Column(
        modifier.height(110.dp).background(couleur, RoundedCornerShape(24.dp)).clickable { onClick() }.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center,
    ) {
        Text(emoji, fontSize = 40.sp)
        Text(texte, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
    }
}

/** La carte d'un moment : nouvelle, choix, résultat, création… */
@Composable
private fun CarteMoment(
    vie: Vie, m: Moment, onOption: (Int) -> Unit, onOk: () -> Unit, onCreer: () -> Unit, onChoisir: (Int) -> Unit,
    onPasser: () -> Unit, onAdopter: (String, Int, Int) -> Unit,
) {
    Column(
        Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(28.dp)).border(3.dp, Jaune, RoundedCornerShape(28.dp))
            .verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (m is Moment.NouvelAnimal) {
            ChoixAnimal(m.titre, m.texte, onAdopter, onPasser)
            return@Column
        }
        val (emoji, texte, persos) = when (m) {
            is Moment.Nouvelle -> Triple(m.emoji, m.texte, m.persos)
            is Moment.Choix -> Triple(m.emoji, m.texte, m.persos)
            is Moment.Resultat -> Triple(m.emoji, m.texte, m.persos)
            is Moment.Creer -> Triple(m.emoji, m.texte, emptyList())
            else -> Triple("✨", "", emptyList())
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(emoji, fontSize = 44.sp)
            for (id in persos.take(3)) vie.perso(id)?.let { p ->
                Box(Modifier.size(64.dp).background(Color(0xFFFFF0F5), CircleShape)) { Portrait(p.ap, p.age(vie.age), Modifier.fillMaxSize()) }
            }
        }
        Text(m.titre, fontSize = 22.sp, fontWeight = FontWeight.Black, color = Violet, textAlign = TextAlign.Center)
        Text(texte, fontSize = 18.sp, textAlign = TextAlign.Center, lineHeight = 25.sp)
        TextButton(onClick = { Lecteur.lire(m.titre + ". " + texte + if (m is Moment.Choix) ". " + m.options.joinToString(". Ou bien : ") else "") }) { Text("🔊 Lire à voix haute") }
        when (m) {
            is Moment.Choix -> for ((i, o) in m.options.withIndex()) Button(
                onClick = { Lecteur.stop(); onOption(i) }, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp), shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = listOf(Ciel, Rose, Menthe, Jaune)[i % 4], contentColor = Color.Black),
            ) { Text(o, fontSize = 17.sp, textAlign = TextAlign.Center) }
            is Moment.Resultat -> {
                if (m.effets.isNotEmpty()) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for ((s, d) in m.effets) if (d != 0) Text(
                        "${s.emoji} ${if (d > 0) "+" else ""}$d", fontSize = 16.sp, fontWeight = FontWeight.Bold,
                        color = if (d > 0) Color(0xFF2E7D32) else Color(0xFFC62828),
                        modifier = Modifier.background(if (d > 0) Color(0xFFE8F5E9) else Color(0xFFFFEBEE), RoundedCornerShape(12.dp)).padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
                BoutonOk(onOk)
            }
            is Moment.Nouvelle -> BoutonOk(onOk)
            is Moment.Creer -> {
                Button(onClick = onCreer, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Text("✏️ Créer ce personnage", fontSize = 18.sp) }
                if (m.choisirParmi.isNotEmpty()) {
                    Text("…ou choisir quelqu'un que tu connais :", fontSize = 15.sp, color = Color.Gray)
                    for (id in m.choisirParmi) vie.perso(id)?.let { p -> CartePerso(p, p.age(vie.age), vie.nomRole(p), onClick = { onChoisir(p.id) }) }
                }
                if (m.role != Role.PETIT_FRERE && m.role != Role.PROF) TextButton(onClick = onPasser) { Text("Pas maintenant") }
            }
            else -> {}
        }
    }
}

@Composable
private fun BoutonOk(onOk: () -> Unit) {
    Button(onClick = { Lecteur.stop(); onOk() }, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(28.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Text("Super ! ➜", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
}

/** Une feuille plein écran qui monte du bas (activités, proches). */
@Composable
private fun Feuille(titre: String, onFermer: () -> Unit, contenu: @Composable ColumnScope.() -> Unit) {
    Box(Modifier.fillMaxSize().background(Color(0x66000000)).clickable { onFermer() }, contentAlignment = Alignment.BottomCenter) {
        Column(
            Modifier.fillMaxWidth().fillMaxHeight(0.82f).background(Fond, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                .clickable(enabled = false) {}.navigationBarsPadding().padding(14.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(titre, fontSize = 22.sp, fontWeight = FontWeight.Black, color = Violet, modifier = Modifier.weight(1f))
                TextButton(onClick = onFermer) { Text("Fermer") }
            }
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp), content = contenu)
        }
    }
}

/** «Mon histoire» : toute la vie, année par année. */
@Composable
private fun Histoire(vie: Vie, onFermer: () -> Unit) {
    val etat = rememberLazyListState(initialFirstVisibleItemIndex = maxOf(0, vie.journal.size - 1))
    Box(Modifier.fillMaxSize().background(Fond).systemBarsPadding()) {
        Column(Modifier.fillMaxSize().padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("📖 L'histoire de ${vie.moi.prenom}", fontSize = 22.sp, fontWeight = FontWeight.Black, color = Violet, modifier = Modifier.weight(1f))
                TextButton(onClick = { Lecteur.stop(); onFermer() }) { Text("Fermer") }
            }
            LazyColumn(state = etat, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(vie.journal) { page ->
                    Column(Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(18.dp)).padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Portrait(vie.moi.ap, page.age, Modifier.size(52.dp))
                            Text(if (page.age == 0) "Naissance" else ansTexte(page.age), fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Violet, modifier = Modifier.weight(1f).padding(start = 8.dp))
                            TextButton(onClick = { Lecteur.lire((if (page.age == 0) "Naissance. " else "${ansTexte(page.age)}. ") + page.lignes.joinToString(". ")) }) { Text("🔊") }
                        }
                        for (l in page.lignes) Text("• $l", fontSize = 16.sp, lineHeight = 22.sp)
                    }
                }
            }
        }
    }
}
