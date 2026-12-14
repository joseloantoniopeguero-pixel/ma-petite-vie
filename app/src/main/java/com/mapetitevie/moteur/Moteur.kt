package com.mapetitevie.moteur

import kotlin.random.Random

/** Contexte d'une histoire : la vie, qui joue quel rôle, et les effets accumulés. */
class Ctx(val v: Vie, val cibles: Map<String, Int>, val rnd: Random) {
    val effets = LinkedHashMap<Stat, Int>()
    fun p(k: String): Perso = cibles[k]?.let { v.perso(it) } ?: v.moi
    fun n(k: String) = p(k).prenom
    /** «e» si c'est une fille (pour accorder : content·e). */
    fun e(k: String) = if (p(k).fille) "e" else ""
    fun il(k: String) = if (p(k).fille) "elle" else "il"
    fun Il(k: String) = if (p(k).fille) "Elle" else "Il"
    fun unUne(k: String) = if (p(k).fille) "une" else "un"
    fun le(k: String) = if (p(k).fille) "la" else "le"
    /** «ta maîtresse Julie», «ton ami Léo», «Mamie Rose». */
    fun qui(k: String): String {
        val x = p(k)
        val r = v.nomRole(x)
        return when (x.role) {
            Role.AMI, Role.PROF, Role.VOISIN, Role.COUSIN -> (if (x.fille) "ta " else "ton ") + r.lowercase() + " " + x.prenom
            else -> if (x.prenom.equals(r, true)) r else "$r ${x.prenom}"
        }
    }
    val moi get() = v.moi.prenom
    val ee get() = if (v.moi.fille) "e" else ""
    val fiere get() = if (v.moi.fille) "fière" else "fier"
    fun fier(k: String) = if (p(k).fille) "fière" else "fier"
    val animal: Animal? get() = cibles["animal"]?.let { id -> v.animaux.firstOrNull { it.id == id } }
    val bete get() = animal?.nom ?: "ton animal"

    fun s(stat: Stat, d: Int) { v.change(stat, d); effets[stat] = (effets[stat] ?: 0) + d }
    fun bonheur(d: Int) = s(Stat.BONHEUR, d)
    fun sante(d: Int) = s(Stat.SANTE, d)
    fun intel(d: Int) = s(Stat.INTELLIGENCE, d)
    fun amitie(d: Int) = s(Stat.AMITIE, d)
    fun crea(d: Int) = s(Stat.CREATIVITE, d)
    fun sport(d: Int) = s(Stat.SPORT, d)
    fun rel(k: String, d: Int) { if (k == "animal") animal?.let { it.relation = (it.relation + d).coerceIn(0, 100) } else p(k).relation = (p(k).relation + d).coerceIn(0, 100) }
    fun flag(f: String) = v.flags.add(f)
    fun a(f: String) = f in v.flags
    fun chance(pct: Int) = rnd.nextInt(100) < pct
    fun <T> un(vararg xs: T): T = xs[rnd.nextInt(xs.size)]
    fun argent(d: Int) { v.argent = maxOf(0, v.argent + d) }
}

class Opt(val texte: Ctx.() -> String, val effet: Ctx.() -> String)

/** Un événement possible. [besoin] = rôles à remplir : "parent", "ami", "prof", "animal", "fratrie", "papi", "famille". */
class Ev(
    val id: String,
    val titre: String,
    val emoji: String,
    val ages: IntRange,
    val besoin: List<String> = emptyList(),
    val poids: Int = 10,
    val unique: Boolean = true,
    val si: (Vie) -> Boolean = { true },
    val texte: Ctx.() -> String,
    val options: List<Opt>,
)

fun o(texte: String, effet: Ctx.() -> String) = Opt({ texte }, effet)
fun od(texte: Ctx.() -> String, effet: Ctx.() -> String) = Opt(texte, effet)

/** Une activité (coûte une étoile d'énergie). */
class Activite(
    val id: String, val nom: String, val emoji: String, val ages: IntRange,
    val prix: Int = 0, val club: Boolean = false, val si: (Vie) -> Boolean = { true },
    val effet: Ctx.() -> String,
)

class Metier(val masc: String, val fem: String, val emoji: String, val etudes: Int, val salaire: Int, val score: (Vie) -> Int) {
    fun nom(fille: Boolean) = if (fille) fem else masc
}

object Moteur {
    const val ACTIONS = 3
    const val FIN = 80

    private fun rnd(v: Vie): Random = Random(v.graine++ * 7919 + v.age)

    fun nouvelleVie(moi: Perso, autres: List<Perso>, animaux: List<Animal>, graine: Long): Vie {
        val v = Vie(id = "vie-$graine", moi = moi.copy(role = Role.MOI), graine = graine)
        v.persos += autres
        v.animaux += animaux
        v.prochainId = (autres.map { it.id } + animaux.map { it.id } + moi.id).max() + 1
        for (t in moi.traits) when (t) {
            Trait.SPORTIF, Trait.COURAGEUX -> v.change(Stat.SPORT, 10)
            Trait.CURIEUX -> v.change(Stat.INTELLIGENCE, 10)
            Trait.ARTISTE -> v.change(Stat.CREATIVITE, 10)
            Trait.GENTIL, Trait.BAVARD -> v.change(Stat.AMITIE, 10)
            Trait.DROLE, Trait.GOURMAND -> v.change(Stat.BONHEUR, 10)
            Trait.CALME, Trait.TIMIDE -> v.change(Stat.SANTE, 5)
        }
        val parents = v.parents.joinToString(" et ") { it.prenom }
        val texte = if (parents.isEmpty()) "Bienvenue au monde, ${moi.prenom} ! Une nouvelle vie commence."
        else "Bienvenue au monde, ${moi.prenom} ! $parents sont tellement heureux de te tenir dans leurs bras."
        v.ecris("👶 Naissance de ${moi.prenom}. $texte")
        v.enAttente += Moment.Nouvelle("Tu es né${if (moi.fille) "e" else ""} !", texte, "👶", v.parents.map { it.id })
        v.actions = 2
        return v
    }

    // ---------------------------------------------------------------- grandir

    fun peutGrandir(v: Vie) = v.enAttente.isEmpty() && !v.finie

    fun grandir(v: Vie) {
        if (!peutGrandir(v)) return
        val r = rnd(v)
        v.age++
        v.persos.forEach { it.faitCetteAnnee.clear() }
        v.animaux.forEach { it.faitCetteAnnee.clear() }
        v.actions = if (v.age < 3) 2 else ACTIONS
        v.flags.removeAll { it.startsWith("an:") }

        // les liens s'usent un peu si on ne s'occupe pas des gens
        for (p in v.persos) p.relation = (p.relation - if (p.role.famille) 1 else 3).coerceIn(0, 100)
        for (a in v.animaux) a.relation = (a.relation - 2).coerceIn(0, 100)
        // la vie suit son cours
        if (v.age in 3..17) v.change(Stat.INTELLIGENCE, 2)
        if (v.age > 60) v.change(Stat.SANTE, -1)
        for (c in v.clubs) Clubs.progresser(v, c)

        anniversaire(v, r)
        etapes(v, r)
        if (v.finie) return

        // un ou deux événements au hasard
        val n = if (v.age < 3) 1 else if (r.nextInt(100) < 55) 2 else 1
        repeat(n) { tirerEvenement(v, r)?.let { v.enAttente += it } }
    }

    private fun anniversaire(v: Vie, r: Random) {
        val famille = v.persos.filter { it.role.famille && it.role != Role.MOI && it.age(v.age) in 6..92 }.ifEmpty { v.amis }
        val donneur = famille.randomOrNull(r)
        val cadeau = Cadeaux.pour(v.age, r)
        val qui = donneur?.let { (if (it.role == Role.PARENT || it.role == Role.PAPI || it.role == Role.TONTON) v.nomRole(it) else it.prenom) }
        val ans = if (v.age == 1) "1 an" else "${v.age} ans"
        val txt = if (qui != null) "Tu as $ans aujourd'hui ! $qui t'offre $cadeau." else "Tu as $ans aujourd'hui ! Tu reçois $cadeau."
        v.change(Stat.BONHEUR, 3)
        donneur?.let { it.relation = minOf(100, it.relation + 2) }
        v.ecris("🎂 $ans : $cadeau${if (qui != null) " de la part de $qui" else ""}.")
        v.enAttente += Moment.Nouvelle("Joyeux anniversaire !", txt, "🎂", listOfNotNull(donneur?.id))
    }

    private fun etapes(v: Vie, r: Random) {
        val a = v.age
        val fille = v.moi.fille
        val e = if (fille) "e" else ""
        when (a) {
            1 -> nouvelle(v, "Tes premiers pas !", "Tu fais tes premiers pas dans le salon. Tout le monde applaudit !", "👣", v.parents.map { it.id })
            2 -> {
                val qui = v.parents.firstOrNull()
                val mot = qui?.let { v.nomRole(it) } ?: v.animaux.firstOrNull()?.nom ?: "gâteau"
                nouvelle(v, "Ton premier mot", "Tu dis ton premier mot : « $mot » ! ${qui?.let { "${it.prenom} est tellement ${if (it.fille) "fière" else "fier"}." } ?: "Tout le monde rit."}", "🗣️", listOfNotNull(qui?.id))
            }
            3 -> nouvelle(v, "L'école maternelle", "C'est la rentrée en Petite section ! Un cartable tout neuf, des crayons de couleur et plein de nouveaux enfants.", "🏫")
            6 -> nouvelle(v, "La grande école", "Tu entres au CP. Cette année, tu vas apprendre à lire et à écrire !", "✏️")
            11 -> nouvelle(v, "Le collège", "Te voilà au collège, en 6e ! Plusieurs professeurs, un emploi du temps, un casier… Tu es grand$e maintenant.", "🎒")
            15 -> nouvelle(v, "Le lycée", "Bienvenue au lycée ! Tu entres en Seconde.", "📚")
            64 -> {
                v.ecris("🌻 La retraite !")
                nouvelle(v, "La retraite !", "Après toutes ces années de travail, c'est la retraite ! Place au jardinage, aux voyages et aux longues promenades.", "🌻")
            }
            FIN -> {
                v.finie = true
                v.ecris("🌈 Fin de l'histoire de ${v.moi.prenom}.")
                nouvelle(v, "Une vie extraordinaire", "Tu as $FIN ans. Quelle belle vie, pleine d'aventures, d'amis et de souvenirs ! Tu peux relire toute ton histoire dans « Mon histoire ».", "🌈")
                return
            }
        }
        // professeur de l'année
        if (a in setOf(3, 6, 8, 10, 11, 13, 15)) {
            val titre = if (a < 11) "Qui est ton maître ou ta maîtresse ?" else "Qui est ton professeur principal ?"
            v.enAttente += Moment.Creer(
                titre, "C'est la rentrée en ${classe(a)} ! Crée la personne qui va t'enseigner cette année, ou choisis quelqu'un que tu connais déjà.",
                Role.PROF, 30, v.parRole(Role.PROF).map { it.id }, "🍎",
            )
        }
        // nouvel ami
        if (a in setOf(3, 6, 9, 11, 15, 19) || (a in 4..40 && v.amis.size < 2 && r.nextInt(100) < 40)) {
            v.enAttente += Moment.Creer(
                "Un nouvel ami !", "Tu rencontres quelqu'un de très sympa${if (a < 18) " à l'école" else ""}. Crée ton nouvel ami ou ta nouvelle amie !",
                Role.AMI, 0, emptyList(), "🤝",
            )
        }
        // un petit frère ou une petite sœur
        if (a in 2..8 && v.parents.isNotEmpty() && v.parRole(Role.PETIT_FRERE).size < 2 && "bebe:$a" !in v.flags && r.nextInt(100) < 12) {
            v.flags += "bebe:$a"
            v.enAttente += Moment.Creer(
                "Un bébé arrive !", "Grande nouvelle : ${v.parents.joinToString(" et ") { it.prenom }} attendent un bébé ! Crée ton petit frère ou ta petite sœur.",
                Role.PETIT_FRERE, -a, emptyList(), "🍼",
            )
        }
        // un animal ?
        if (a in 6..14 && v.animaux.isEmpty() && "proposeAnimal" !in v.flags && r.nextInt(100) < 30) {
            v.flags += "proposeAnimal"
            v.enAttente += Moment.NouvelAnimal("Un animal à la maison ?", "${v.parents.firstOrNull()?.let { v.nomRole(it) } ?: "Quelqu'un"} te fait une surprise : on va adopter un animal ! Lequel veux-tu ?")
        }
        // école : bulletin, brevet, bac
        if (a in 7..18) bulletin(v, a - 1, r)
        if (a == 15) {
            val ok = v.moyenne >= 9 || r.nextInt(100) < 30
            v.flags += if (ok) "brevet" else "pasBrevet"
            v.ecris(if (ok) "🎉 Brevet réussi !" else "Brevet raté de peu.")
            nouvelle(v, "Le brevet", if (ok) "Tu as réussi ton brevet des collèges ! Bravo !" else "Le brevet, c'est raté de peu… Ce n'est pas grave, tu passes quand même au lycée !", if (ok) "🎉" else "😕")
        }
        if (a == 18 || (a in 19..21 && "bac" !in v.flags && "rebac" in v.flags)) {
            val ok = v.moyenne >= 10 || r.nextInt(100) < 25 + v.stat(Stat.INTELLIGENCE) / 4
            if (ok) {
                v.flags += "bac"
                val mention = when { v.moyenne >= 16 -> " avec la mention Très bien"; v.moyenne >= 14 -> " avec la mention Bien"; v.moyenne >= 12 -> " avec la mention Assez bien"; else -> "" }
                v.ecris("🎓 Bac obtenu$mention !")
                v.change(Stat.BONHEUR, 10)
                nouvelle(v, "Le bac !", "Tu as ton bac$mention ! Toute la famille fait la fête.", "🎓", v.parents.map { it.id })
            } else {
                v.flags += "rebac"
                v.ecris("Bac raté cette fois-ci.")
                nouvelle(v, "Le bac", "Zut, le bac est raté cette fois-ci. Tu pourras le repasser l'année prochaine. Courage !", "📖")
            }
        }
        // orientation après le bac
        if (a >= 18 && v.etudes == null && v.metier == null && "orientation" !in v.flags && ("bac" in v.flags || a >= 20)) {
            v.flags += "orientation"
            v.enAttente += Moment.Choix(
                "Et maintenant ?", "orientation",
                "Le lycée, c'est fini ! Que veux-tu faire ?", "🧭",
                if ("bac" in v.flags) listOf("Aller à l'université (5 ans d'études)", "Faire une école professionnelle (2 ans)", "Travailler tout de suite")
                else listOf("Faire une école professionnelle (2 ans)", "Travailler tout de suite"),
            )
        }
        if (v.etudes != null && v.metier == null) {
            v.anneesEtudes++
            val duree = if (v.etudes == "longues") 5 else if (v.etudes == "courtes") 2 else 0
            if (v.anneesEtudes > duree) choixMetier(v, r)
            else v.change(Stat.INTELLIGENCE, 3)
        }
        if (a == 20 && "appart" !in v.flags) {
            v.flags += "appart"
            v.ecris("🏠 Premier appartement.")
            nouvelle(v, "Ton premier appartement", "Tu déménages dans ton premier appartement ! Il est petit, mais c'est chez toi.", "🏠")
        }
        // travail
        if (v.metier != null && a < 64) {
            v.argent += v.salaire
            if (r.nextInt(100) < 12 && v.stat(Stat.INTELLIGENCE) > 50) {
                v.salaire += v.salaire / 5
                v.ecris("📈 Promotion au travail !")
                nouvelle(v, "Promotion !", "Ton patron est très content de toi : tu as une promotion ! Ton salaire augmente.", "📈")
            }
        }
        if (a >= 64) v.argent += 300
    }

    private fun nouvelle(v: Vie, titre: String, texte: String, emoji: String, persos: List<Int> = emptyList()) {
        v.enAttente += Moment.Nouvelle(titre, texte, emoji, persos)
    }

    private fun bulletin(v: Vie, ageClasse: Int, r: Random) {
        val cls = classe(ageClasse) ?: return
        if (ageClasse < 6) return
        val devoirs = v.flags.count { it.startsWith("devoirs:$ageClasse") }
        val note = (6.0 + v.stat(Stat.INTELLIGENCE) / 9.0 + devoirs * 0.8 + (r.nextDouble() * 3 - 1.5)).coerceIn(4.0, 19.5)
        v.moyenne = Math.round(note * 2) / 2.0
        val mot = when {
            v.moyenne >= 16 -> "Excellent travail, félicitations !"
            v.moyenne >= 13 -> "Très bon travail, continue comme ça !"
            v.moyenne >= 10 -> "Bon travail. Tu peux encore progresser."
            else -> "Il faut travailler un peu plus, mais je crois en toi !"
        }
        val prof = v.prof
        val txt = "Ta moyenne en $cls : ${fmt(v.moyenne)}/20.\n« $mot »" + (prof?.let { " — ${v.nomRole(it)} ${it.prenom}" } ?: "")
        v.ecris("📝 Bulletin de $cls : ${fmt(v.moyenne)}/20.")
        if (v.moyenne >= 13) v.change(Stat.BONHEUR, 3)
        v.enAttente += Moment.Nouvelle("Le bulletin de fin d'année", txt, "📝", listOfNotNull(prof?.id))
    }

    fun fmt(d: Double) = if (d % 1.0 == 0.0) d.toInt().toString() else d.toString().replace('.', ',')

    private fun choixMetier(v: Vie, r: Random) {
        if ("choixMetier" in v.flags) return
        v.flags += "choixMetier"
        val niveau = when (v.etudes) { "longues" -> 2; "courtes" -> 1; else -> 0 }
        val possibles = Metiers.tous.filter { it.etudes <= niveau }.sortedByDescending { it.score(v) + r.nextInt(20) }
        val options = (possibles.take(4) + possibles.filter { it.etudes == 0 }.take(1)).distinct().take(5)
        v.enAttente += Moment.Choix(
            "Quel métier ?", "metier", "C'est le moment de choisir ton métier ! Voici ce qui te correspond le mieux :", "💼",
            options.map { "${it.emoji} ${it.nom(v.moi.fille)}" },
        )
        v.flags += "metiers=" + options.joinToString(",") { Metiers.tous.indexOf(it).toString() }
    }

    // ---------------------------------------------------------------- événements

    private fun tirerEvenement(v: Vie, r: Random): Moment? {
        val possibles = Evenements.tous.filter { e ->
            v.age in e.ages && e.si(v) && (!e.unique || e.id !in v.vus) && (v.vus[e.id] ?: -9) < v.age - 2 &&
                e.besoin.all { b -> candidats(v, b).isNotEmpty() } && v.enAttente.none { it is Moment.Choix && it.evenement == e.id }
        }
        if (possibles.isEmpty()) return null
        val total = possibles.sumOf { it.poids }
        var x = r.nextInt(total)
        val e = possibles.first { x -= it.poids; x < 0 }
        val cibles = e.besoin.associateWith { b -> candidats(v, b).random(r) }
        v.vus[e.id] = v.age
        val ctx = Ctx(v, cibles, r)
        val persos = cibles.filterKeys { it != "animal" }.values.toList()
        return Moment.Choix(e.titre, e.id, e.texte(ctx), e.emoji, e.options.map { it.texte(ctx) }, cibles, persos)
    }

    private fun candidats(v: Vie, besoin: String): List<Int> = when (besoin) {
        "parent" -> v.parents.map { it.id }
        "ami" -> v.amis.map { it.id }
        "ami2" -> if (v.amis.size >= 2) v.amis.map { it.id } else emptyList()
        "prof" -> listOfNotNull(v.profId)
        "animal" -> v.animaux.map { it.id }
        "fratrie" -> v.fratrie.map { it.id }
        "papi" -> v.parRole(Role.PAPI).map { it.id }
        "famille" -> v.persos.filter { it.role.famille }.map { it.id }
        "voisin" -> v.parRole(Role.VOISIN).map { it.id }
        else -> emptyList()
    }

    // ---------------------------------------------------------------- réponses

    /** Le joueur a choisi l'option [i] du moment en cours. */
    fun repondre(v: Vie, i: Int) {
        val m = v.enAttente.firstOrNull() as? Moment.Choix ?: return
        v.enAttente.removeAt(0)
        val r = rnd(v)
        when (m.evenement) {
            "orientation" -> {
                val texte = m.options[i]
                v.etudes = when { texte.startsWith("Aller") -> "longues"; texte.startsWith("Faire") -> "courtes"; else -> "aucune" }
                v.anneesEtudes = 0
                v.ecris("🧭 ${texte}.")
                if (v.etudes == "aucune") choixMetier(v, r)
                v.enAttente.add(0, Moment.Resultat("C'est décidé !", when (v.etudes) {
                    "longues" -> "Direction l'université ! Tu vas beaucoup apprendre."
                    "courtes" -> "Tu entres dans une école pour apprendre un métier."
                    else -> "Tu vas chercher ton premier travail !"
                }, emptyMap(), "🧭"))
                // pour «travailler tout de suite», le choix du métier vient juste après
                if (v.etudes == "aucune") v.enAttente.add(1, v.enAttente.removeAt(v.enAttente.indexOfLast { it is Moment.Choix && it.evenement == "metier" }))
            }
            "metier" -> {
                val idx = v.flags.first { it.startsWith("metiers=") }.substringAfter("=").split(",")[i].toInt()
                val met = Metiers.tous[idx]
                v.metier = met.nom(v.moi.fille)
                v.salaire = met.salaire
                v.etudes = v.etudes ?: "aucune"
                v.change(Stat.BONHEUR, 8)
                v.ecris("${met.emoji} Premier travail : ${v.metier} !")
                v.enAttente.add(0, Moment.Resultat("Ton premier travail !", "Tu deviens ${v.metier} ! ${met.emoji}", mapOf(Stat.BONHEUR to 8), met.emoji))
            }
            else -> {
                val e = Evenements.tous.firstOrNull { it.id == m.evenement } ?: return
                val ctx = Ctx(v, m.cibles, r)
                val opt = e.options.getOrNull(i) ?: return
                val res = opt.effet(ctx)
                v.ecris("${e.emoji} ${e.titre} : $res")
                v.enAttente.add(0, Moment.Resultat(e.titre, res, ctx.effets.toMap(), e.emoji, m.persos))
                if (v.flags.remove("veutAnimal")) v.enAttente.add(1, Moment.NouvelAnimal("Ton nouveau compagnon", "Quel animal adoptes-tu ?"))
            }
        }
    }

    /** Fermer une nouvelle ou un résultat. */
    fun ok(v: Vie) {
        val m = v.enAttente.firstOrNull() ?: return
        if (m is Moment.Nouvelle || m is Moment.Resultat) v.enAttente.removeAt(0)
    }

    /** Créer le personnage demandé (ou en choisir un existant avec [existant]). */
    fun creer(v: Vie, p: Perso?, existant: Int? = null) {
        val m = v.enAttente.firstOrNull() as? Moment.Creer ?: return
        v.enAttente.removeAt(0)
        val perso = if (existant != null) v.perso(existant) ?: return
        else p!!.copy(id = v.prochainId++, role = m.role, ecart = if (m.role == Role.PROF) p.ecart.takeIf { it != 0 } ?: 30 else m.ecart, rencontre = v.age).also { v.persos += it }
        when (m.role) {
            Role.PROF -> {
                v.profId = perso.id
                perso.faitCetteAnnee += "prof"
                v.ecris("🍎 ${v.nomRole(perso)} de l'année : ${perso.prenom}.")
            }
            Role.AMI -> { v.change(Stat.AMITIE, 5); v.ecris("🤝 Nouvel${if (perso.fille) "le" else ""} ami${if (perso.fille) "e" else ""} : ${perso.prenom} !") }
            Role.PETIT_FRERE -> { v.change(Stat.BONHEUR, 5); v.ecris("🍼 Naissance de ${perso.prenom}, ${if (perso.fille) "ta petite sœur" else "ton petit frère"} !") }
            else -> v.ecris("✨ ${perso.prenom} entre dans ta vie.")
        }
    }

    /** Refuser une demande de création (par exemple : pas de nouvel ami maintenant). */
    fun passer(v: Vie) {
        val m = v.enAttente.firstOrNull() ?: return
        if (m is Moment.Creer && m.role != Role.PETIT_FRERE && m.role != Role.PROF) v.enAttente.removeAt(0)
        if (m is Moment.NouvelAnimal) { v.enAttente.removeAt(0); v.ecris("Finalement, pas d'animal pour le moment.") }
    }

    fun adopter(v: Vie, nom: String, espece: Int, couleur: Int) {
        val m = v.enAttente.firstOrNull()
        if (m is Moment.NouvelAnimal) v.enAttente.removeAt(0)
        val a = Animal(v.prochainId++, nom, espece, couleur, v.age)
        v.animaux += a
        v.change(Stat.BONHEUR, 8)
        v.ecris("🐾 Arrivée de $nom à la maison !")
    }

    // ---------------------------------------------------------------- activités et relations

    fun activites(v: Vie): List<Activite> = Activites.toutes.filter { v.age in it.ages && it.si(v) }

    fun faire(v: Vie, act: Activite) {
        if (v.actions <= 0 || v.enAttente.isNotEmpty()) return
        if (act.prix > v.argent && v.age >= 18) {
            v.enAttente += Moment.Resultat(act.nom, "Tu n'as pas assez d'argent pour ça (il faut ${act.prix} €).", emptyMap(), "💸")
            return
        }
        v.actions--
        if (v.age >= 18) v.argent -= act.prix
        val ctx = Ctx(v, emptyMap(), rnd(v))
        val res = act.effet(ctx)
        if (act.club) v.clubs += act.id.removePrefix("club:")
        v.ecris("${act.emoji} $res")
        v.enAttente += Moment.Resultat(act.nom, res, ctx.effets.toMap(), act.emoji)
    }

    fun interactions(v: Vie, p: Perso): List<Interaction> = Relations.pour(v, p).filter { it.id !in p.faitCetteAnnee }
    fun interactions(v: Vie, a: Animal): List<Interaction> = Relations.pourAnimal(v, a).filter { it.id !in a.faitCetteAnnee }

    fun interagir(v: Vie, p: Perso, i: Interaction) {
        if (v.enAttente.isNotEmpty() || i.id in p.faitCetteAnnee) return
        p.faitCetteAnnee += i.id
        val ctx = Ctx(v, mapOf("x" to p.id), rnd(v))
        val res = i.effet(ctx)
        v.ecris("${i.emoji} $res")
        v.enAttente += Moment.Resultat(i.nom, res, ctx.effets.toMap(), i.emoji, listOf(p.id))
    }

    fun interagir(v: Vie, a: Animal, i: Interaction) {
        if (v.enAttente.isNotEmpty() || i.id in a.faitCetteAnnee) return
        a.faitCetteAnnee += i.id
        val ctx = Ctx(v, mapOf("animal" to a.id), rnd(v))
        val res = i.effet(ctx)
        v.ecris("${i.emoji} $res")
        v.enAttente += Moment.Resultat(i.nom, res, ctx.effets.toMap(), i.emoji)
    }
}

class Interaction(val id: String, val nom: String, val emoji: String, val effet: Ctx.() -> String)
