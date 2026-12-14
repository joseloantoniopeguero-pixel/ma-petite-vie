package com.mapetitevie.moteur

import kotlinx.serialization.Serializable

enum class Stat(val nom: String, val emoji: String) {
    BONHEUR("Bonheur", "😊"),
    SANTE("Santé", "❤️"),
    INTELLIGENCE("Intelligence", "🧠"),
    AMITIE("Amitié", "🤝"),
    CREATIVITE("Créativité", "🎨"),
    SPORT("Sport", "⚽"),
}

enum class Trait(private val masc: String, private val fem: String, val emoji: String) {
    GENTIL("Gentil", "Gentille", "💖"), DROLE("Drôle", "Drôle", "😂"), SPORTIF("Sportif", "Sportive", "🏃"), CURIEUX("Curieux", "Curieuse", "🔍"),
    ARTISTE("Artiste", "Artiste", "🎨"), TIMIDE("Timide", "Timide", "🙈"), BAVARD("Bavard", "Bavarde", "💬"), CALME("Calme", "Calme", "🌙"),
    GOURMAND("Gourmand", "Gourmande", "🍰"), COURAGEUX("Courageux", "Courageuse", "🦁"),
    ;
    fun nom(fille: Boolean) = if (fille) fem else masc
}

/** Qui est ce personnage pour moi. [ecart] = différence d'âge habituelle avec moi. */
enum class Role(val masc: String, val fem: String, val famille: Boolean, val ecart: Int) {
    MOI("Moi", "Moi", true, 0),
    PARENT("Papa", "Maman", true, 31),
    GRAND_FRERE("Grand frère", "Grande sœur", true, 4),
    PETIT_FRERE("Petit frère", "Petite sœur", true, -3),
    JUMEAU("Jumeau", "Jumelle", true, 0),
    PAPI("Papi", "Mamie", true, 60),
    TONTON("Tonton", "Tata", true, 34),
    COUSIN("Cousin", "Cousine", true, 1),
    AMI("Ami", "Amie", false, 0),
    PROF("Maître", "Maîtresse", false, 30),
    VOISIN("Voisin", "Voisine", false, 40),
    ;
    fun nom(fille: Boolean) = if (fille) fem else masc
}

@Serializable
data class Apparence(
    val fille: Boolean = true,
    val peau: Int = 0,
    val coiffure: Int = 0,
    val couleurCheveux: Int = 0,
    val yeux: Int = 0,
    val couleurYeux: Int = 0,
    val bouche: Int = 0,
    val haut: Int = 0,
    val couleurHaut: Int = 0,
    val accessoire: Int = 0,
    val couleurAccessoire: Int = 0,
)

@Serializable
data class Perso(
    val id: Int,
    val prenom: String,
    val role: Role,
    val ap: Apparence,
    val traits: List<Trait> = emptyList(),
    /** Âge du personnage = mon âge + ecart. */
    val ecart: Int = 0,
    var relation: Int = 60,
    /** Mon âge quand on s'est rencontrés. */
    val rencontre: Int = 0,
    /** Ce que j'ai déjà fait avec lui cette année (une fois par an). */
    val faitCetteAnnee: MutableSet<String> = mutableSetOf(),
) {
    val fille get() = ap.fille
    fun nomRole(): String = role.nom(ap.fille)
    fun age(monAge: Int) = maxOf(0, monAge + ecart)
}

@Serializable
data class Animal(
    val id: Int,
    val nom: String,
    val espece: Int,
    val couleur: Int,
    val adopte: Int,
    var relation: Int = 70,
    val faitCetteAnnee: MutableSet<String> = mutableSetOf(),
)

@Serializable
data class Page(val age: Int, val lignes: MutableList<String> = mutableListOf())

/** Ce que la vie attend du joueur (à montrer à l'écran, dans l'ordre). */
@Serializable
sealed class Moment {
    abstract val titre: String

    /** Juste une nouvelle à lire. */
    @Serializable
    data class Nouvelle(override val titre: String, val texte: String, val emoji: String = "✨", val persos: List<Int> = emptyList()) : Moment()

    /** Un événement avec des choix. [cibles] = qui joue quel rôle dans cette histoire. */
    @Serializable
    data class Choix(
        override val titre: String, val evenement: String, val texte: String, val emoji: String,
        val options: List<String>, val cibles: Map<String, Int> = emptyMap(), val persos: List<Int> = emptyList(),
    ) : Moment()

    /** Il faut créer (ou choisir) un personnage : nouvel ami, maîtresse de l'année, bébé… */
    @Serializable
    data class Creer(
        override val titre: String, val texte: String, val role: Role, val ecart: Int,
        val choisirParmi: List<Int> = emptyList(), val emoji: String = "✏️",
    ) : Moment()

    /** Choisir un nouvel animal. */
    @Serializable
    data class NouvelAnimal(override val titre: String, val texte: String) : Moment()

    /** Résultat d'un choix (ce qui s'est passé et ce que ça a changé). */
    @Serializable
    data class Resultat(override val titre: String, val texte: String, val effets: Map<Stat, Int>, val emoji: String = "👉", val persos: List<Int> = emptyList()) : Moment()
}

@Serializable
class Vie(
    val id: String,
    val moi: Perso,
    val persos: MutableList<Perso> = mutableListOf(),
    val animaux: MutableList<Animal> = mutableListOf(),
    var age: Int = 0,
    val stats: MutableMap<Stat, Int> = Stat.entries.associateWith { 50 }.toMutableMap(),
    var argent: Int = 0,
    /** Moyenne générale sur 20 (école). */
    var moyenne: Double = 12.0,
    var etudes: String? = null,
    var anneesEtudes: Int = 0,
    var metier: String? = null,
    var salaire: Int = 0,
    val flags: MutableSet<String> = mutableSetOf(),
    val clubs: MutableList<String> = mutableListOf(),
    val journal: MutableList<Page> = mutableListOf(),
    var actions: Int = 0,
    val vus: MutableMap<String, Int> = mutableMapOf(),
    val enAttente: MutableList<Moment> = mutableListOf(),
    var prochainId: Int = 1,
    var graine: Long = 1,
    var finie: Boolean = false,
) {
    fun perso(id: Int): Perso? = if (id == moi.id) moi else persos.firstOrNull { it.id == id }
    fun stat(s: Stat) = stats[s] ?: 50
    fun change(s: Stat, d: Int) { stats[s] = (stat(s) + d).coerceIn(0, 100) }
    fun page(): Page = journal.lastOrNull()?.takeIf { it.age == age } ?: Page(age).also { journal += it }
    fun ecris(ligne: String) { page().lignes += ligne }
    fun parRole(vararg r: Role) = persos.filter { it.role in r }
    val parents get() = parRole(Role.PARENT)
    val amis get() = parRole(Role.AMI)
    val fratrie get() = parRole(Role.GRAND_FRERE, Role.PETIT_FRERE, Role.JUMEAU).filter { it.age(age) >= 0 }
    var profId: Int? = null
    val prof get() = profId?.let { perso(it) }
    val etape get() = Etape.de(age, this)

    /** «Maman», «Mamie», «ta maîtresse»… (le prof change de nom au collège). */
    fun nomRole(p: Perso): String =
        if (p.role == Role.PROF && age >= 11) (if (p.fille) "Professeure" else "Professeur") else p.nomRole()
}

enum class Etape(val nom: String, val emoji: String) {
    BEBE("Bébé", "🍼"),
    MATERNELLE("Maternelle", "🧸"),
    PRIMAIRE("École primaire", "✏️"),
    COLLEGE("Collège", "🎒"),
    LYCEE("Lycée", "📚"),
    ETUDES("Études", "🎓"),
    TRAVAIL("Vie d'adulte", "💼"),
    RETRAITE("Retraite", "🌻"),
    ;
    companion object {
        fun de(age: Int, v: Vie? = null): Etape = when {
            age < 3 -> BEBE
            age < 6 -> MATERNELLE
            age < 11 -> PRIMAIRE
            age < 15 -> COLLEGE
            age < 18 -> LYCEE
            v != null && v.metier == null && age < 26 -> ETUDES
            age < 64 -> TRAVAIL
            else -> RETRAITE
        }
    }
}

/** Nom de la classe selon l'âge (système français). */
fun classe(age: Int): String? = when (age) {
    3 -> "Petite section"; 4 -> "Moyenne section"; 5 -> "Grande section"
    6 -> "CP"; 7 -> "CE1"; 8 -> "CE2"; 9 -> "CM1"; 10 -> "CM2"
    11 -> "6e"; 12 -> "5e"; 13 -> "4e"; 14 -> "3e"
    15 -> "Seconde"; 16 -> "Première"; 17 -> "Terminale"
    else -> null
}
