package com.mapetitevie.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mapetitevie.moteur.*
import kotlin.random.Random

val Fond = Color(0xFFFFF6EC)
val Violet = Color(0xFF7E57C2)
val Rose = Color(0xFFFF8FB1)
val Jaune = Color(0xFFFFD54F)
val Menthe = Color(0xFF7DD3C0)
val Ciel = Color(0xFF8EC5FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Lecteur.init(this)
        val demo = intent.getStringExtra("demo")
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Violet, secondary = Rose, background = Fond, surface = Color.White)) {
                Surface(color = Fond) { App(demo) }
            }
        }
    }
}

private sealed class Ecran {
    object Accueil : Ecran()
    object Creation : Ecran()
    class Jeu(val vie: Vie) : Ecran()
}

@Composable
fun App(demo: String? = null) {
    val ctx = LocalContext.current
    var ecran by remember {
        mutableStateOf<Ecran>(
            when {
                demo == "editeur" -> Ecran.Creation
                demo?.toIntOrNull() != null -> Ecran.Jeu(vieDemo(demo.toInt()).also { Sauvegarde.garder(ctx, it) })
                else -> Ecran.Accueil
            },
        )
    }
    when (val e = ecran) {
        Ecran.Accueil -> Accueil(onNouvelle = { ecran = Ecran.Creation }, onOuvrir = { ecran = Ecran.Jeu(it) })
        Ecran.Creation -> {
            BackHandler { ecran = Ecran.Accueil }
            Creation(onAnnuler = { ecran = Ecran.Accueil }) { v -> Sauvegarde.garder(ctx, v); ecran = Ecran.Jeu(v) }
        }
        is Ecran.Jeu -> {
            BackHandler { Lecteur.stop(); ecran = Ecran.Accueil }
            EcranVie(e.vie, onAccueil = { Lecteur.stop(); ecran = Ecran.Accueil })
        }
    }
}

@Composable
fun Logo() {
    val couleurs = listOf(Rose, Color(0xFFFFA726), Jaune, Color(0xFF66BB6A), Ciel, Violet)
    Row {
        "Ma Petite Vie".forEachIndexed { i, ch ->
            Text(ch.toString(), fontSize = 38.sp, fontWeight = FontWeight.Black, color = if (ch == ' ') Color.Transparent else couleurs[i % couleurs.size],
                modifier = Modifier.graphicsLayer { rotationZ = if (i % 2 == 0) -4f else 4f })
        }
    }
}

@Composable
private fun Accueil(onNouvelle: () -> Unit, onOuvrir: (Vie) -> Unit) {
    val ctx = LocalContext.current
    var vies by remember { mutableStateOf(Sauvegarde.toutes(ctx)) }
    var aEffacer by remember { mutableStateOf<Vie?>(null) }
    Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFFFFE3EE), Fond))).systemBarsPadding().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(12.dp))
        Logo()
        Text("Crée ta famille, tes amis… et vis ta vie !", fontSize = 16.sp, color = Color.DarkGray, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onNouvelle, modifier = Modifier.fillMaxWidth().height(64.dp), shape = RoundedCornerShape(32.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Text("✨ Nouvelle vie", fontSize = 22.sp, fontWeight = FontWeight.Black) }
        Spacer(Modifier.height(16.dp))
        if (vies.isNotEmpty()) Text("Mes vies", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Violet, modifier = Modifier.align(Alignment.Start))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            items(vies, key = { it.id }) { v ->
                Row(
                    Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(20.dp)).clickable { onOuvrir(v) }.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Portrait(v.moi.ap, v.age, Modifier.size(64.dp))
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(v.moi.prenom, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("${ansTexte(v.age)} · ${v.etape.emoji} ${v.etape.nom}" + (if (v.finie) " · terminée" else ""), color = Color.Gray)
                    }
                    TextButton(onClick = { aEffacer = v }) { Text("🗑️", fontSize = 20.sp) }
                }
            }
        }
    }
    aEffacer?.let { v ->
        AlertDialog(
            onDismissRequest = { aEffacer = null },
            title = { Text("Effacer la vie de ${v.moi.prenom} ?") },
            text = { Text("Toute son histoire sera perdue pour toujours.") },
            confirmButton = { TextButton(onClick = { Sauvegarde.effacer(ctx, v); vies = Sauvegarde.toutes(ctx); aEffacer = null }) { Text("Effacer") } },
            dismissButton = { TextButton(onClick = { aEffacer = null }) { Text("Garder") } },
        )
    }
}

/** Pour les essais : une vie inventée qui avance toute seule jusqu'à [age] ans. */
fun vieDemo(age: Int): Vie {
    val r = Random(age.toLong())
    fun p(id: Int, role: Role, fille: Boolean) = Perso(id, prenomAuHasard(role, fille, r), role, apparenceAuHasard(fille, r), listOf(Trait.entries.random(r)), role.ecart)
    val v = Moteur.nouvelleVie(p(1, Role.MOI, true).copy(prenom = "Emma"), listOf(p(2, Role.PARENT, true), p(3, Role.PARENT, false), p(4, Role.PAPI, true)), listOf(Animal(5, "Biscuit", 0, 0, 0)), age.toLong() + 7)
    var pas = 0
    while (v.age < age && pas++ < 3000) {
        when (val m = v.enAttente.firstOrNull()) {
            null -> { Moteur.activites(v).firstOrNull()?.let { Moteur.faire(v, it); Moteur.ok(v) }; Moteur.grandir(v) }
            is Moment.Nouvelle, is Moment.Resultat -> Moteur.ok(v)
            is Moment.Choix -> Moteur.repondre(v, r.nextInt(m.options.size))
            is Moment.Creer -> Moteur.creer(v, p(0, m.role, r.nextBoolean()))
            is Moment.NouvelAnimal -> Moteur.adopter(v, "Caramel", 1, 1)
        }
    }
    return v
}

fun ansTexte(age: Int) = if (age <= 1) "$age an" else "$age ans"

// ------------------------------------------------------------------ création d'une vie

private val RolesFamille = listOf(Role.PARENT, Role.GRAND_FRERE, Role.JUMEAU, Role.PAPI, Role.TONTON, Role.COUSIN)

@Composable
private fun Creation(onAnnuler: () -> Unit, onPret: (Vie) -> Unit) {
    var etape by remember { mutableIntStateOf(0) }
    var moi by remember { mutableStateOf<Perso?>(null) }
    val famille = remember { mutableStateListOf<Perso>() }
    var edition by remember { mutableStateOf<Pair<Role, Perso?>?>(null) }
    var choixRole by remember { mutableStateOf(false) }
    var prochain by remember { mutableIntStateOf(10) }

    val ed = edition
    if (etape == 0) {
        Editeur("Crée-toi !", Role.MOI, 8, moi, onAnnuler = onAnnuler, onValider = { moi = it.copy(id = 1); etape = 1 })
        return
    }
    if (ed != null) {
        val (role, depart) = ed
        Editeur(
            if (depart == null) "Crée ${articleRole(role)}" else "Modifie ${depart.prenom}", role, maxOf(1, 8 + role.ecart), depart,
            filleParDefaut = famille.count { it.role == Role.PARENT } == 0,
            onAnnuler = { edition = null },
            onValider = { p ->
                if (depart == null) famille += p.copy(id = prochain++)
                else famille[famille.indexOfFirst { it.id == depart.id }] = p.copy(id = depart.id)
                edition = null
            },
        )
        return
    }
    if (etape == 2) {
        Column(Modifier.fillMaxSize().systemBarsPadding().verticalScroll(rememberScrollState()).padding(16.dp)) {
            ChoixAnimal("As-tu un animal ?", "Tu peux en avoir un dès le début… ou plus tard !",
                onAdopter = { nom, esp, coul -> onPret(Moteur.nouvelleVie(moi!!, famille.toList(), listOf(Animal(prochain++, nom, esp, coul, 0)), Random.nextLong(1, Long.MAX_VALUE / 8))) },
                onNon = { onPret(Moteur.nouvelleVie(moi!!, famille.toList(), emptyList(), Random.nextLong(1, Long.MAX_VALUE / 8))) })
        }
        return
    }
    // étape 1 : la famille
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Ta famille", fontSize = 26.sp, fontWeight = FontWeight.Black, color = Violet, modifier = Modifier.weight(1f))
            TextButton(onClick = { etape = 0 }) { Text("Retour") }
        }
        Text("Crée les personnes qui t'entourent : Maman, Papa, tes frères et sœurs, tes grands-parents…", fontSize = 16.sp)
        Spacer(Modifier.height(10.dp))
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                moi?.let { m ->
                    CartePerso(m, 8, "C'est toi !", onClick = { etape = 0 })
                }
            }
            items(famille, key = { it.id }) { p ->
                CartePerso(p, maxOf(1, 8 + p.ecart), p.nomRole(), onClick = { edition = p.role to p }, onEffacer = { famille.remove(p) })
            }
            item {
                OutlinedButton(onClick = { choixRole = true }, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(28.dp)) {
                    Text("➕ Ajouter quelqu'un de ta famille", fontSize = 17.sp)
                }
            }
        }
        Button(onClick = { etape = 2 }, modifier = Modifier.fillMaxWidth().height(60.dp), shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Violet)) {
            Text(if (famille.isEmpty()) "Continuer sans famille" else "Suivant ➜", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
    if (choixRole) AlertDialog(
        onDismissRequest = { choixRole = false },
        title = { Text("Qui veux-tu ajouter ?") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                for (r in RolesFamille) OutlinedButton(onClick = { choixRole = false; edition = r to null }, modifier = Modifier.fillMaxWidth()) {
                    Text("${r.fem} ou ${r.masc}".replace("Maman ou Papa", "Maman ou Papa"), fontSize = 16.sp)
                }
            }
        },
        confirmButton = { TextButton(onClick = { choixRole = false }) { Text("Annuler") } },
    )
}

fun articleRole(r: Role) = when (r) {
    Role.PARENT -> "Maman ou Papa"
    Role.GRAND_FRERE -> "ton grand frère ou ta grande sœur"
    Role.JUMEAU -> "ton jumeau ou ta jumelle"
    Role.PAPI -> "Mamie ou Papi"
    Role.TONTON -> "Tata ou Tonton"
    Role.COUSIN -> "ton cousin ou ta cousine"
    Role.AMI -> "ton nouvel ami ou ta nouvelle amie"
    Role.PROF -> "ton maître ou ta maîtresse"
    Role.PETIT_FRERE -> "le bébé"
    else -> "quelqu'un"
}

@Composable
fun CartePerso(p: Perso, age: Int, sousTitre: String, onClick: (() -> Unit)? = null, onEffacer: (() -> Unit)? = null, droite: @Composable (() -> Unit)? = null) {
    Row(
        Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(20.dp))
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(60.dp).background(Color(0xFFFFF0F5), CircleShape)) { Portrait(p.ap, age, Modifier.fillMaxSize()) }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(p.prenom, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text(sousTitre, color = Color.Gray, fontSize = 14.sp)
        }
        droite?.invoke()
        if (onEffacer != null) TextButton(onClick = onEffacer) { Text("✖", fontSize = 18.sp, color = Color.Gray) }
    }
}
