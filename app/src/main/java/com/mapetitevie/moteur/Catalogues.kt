package com.mapetitevie.moteur

import kotlin.random.Random

object Cadeaux {
    private val bebe = listOf("un doudou tout doux", "un hochet qui fait de la musique", "un livre en tissu", "un petit train en bois", "des cubes de toutes les couleurs")
    private val petit = listOf("une boîte de feutres", "un puzzle de dinosaures", "une poupée", "une voiture télécommandée", "un déguisement de super-héros", "une trottinette", "un ballon", "des Lego")
    private val enfant = listOf("un vélo tout neuf", "un livre d'aventures", "un jeu de société", "une boîte de magie", "un kit de peinture", "des patins à roulettes", "un télescope", "un aquarium")
    private val ado = listOf("des écouteurs", "un appareil photo", "un skateboard", "une guitare", "des places de concert", "un roman passionnant", "un sweat trop stylé")
    private val adulte = listOf("un bon restaurant", "un livre de cuisine", "une plante verte", "un week-end à la mer", "une montre", "un joli tableau", "une machine à café")
    private val senior = listOf("un album photo de famille", "des graines pour le jardin", "un pull tricoté main", "un voyage en train", "un puzzle de 1000 pièces")
    fun pour(age: Int, r: Random): String = when {
        age < 3 -> bebe; age < 7 -> petit; age < 12 -> enfant; age < 18 -> ado; age < 64 -> adulte; else -> senior
    }.random(r)
}

object Clubs {
    class Club(val id: String, val nom: String, val emoji: String, val stat: Stat, val stat2: Stat)
    val tous = listOf(
        Club("foot", "Football", "⚽", Stat.SPORT, Stat.AMITIE),
        Club("danse", "Danse", "💃", Stat.SPORT, Stat.CREATIVITE),
        Club("judo", "Judo", "🥋", Stat.SPORT, Stat.SANTE),
        Club("natation", "Natation", "🏊", Stat.SPORT, Stat.SANTE),
        Club("piano", "Piano", "🎹", Stat.CREATIVITE, Stat.INTELLIGENCE),
        Club("guitare", "Guitare", "🎸", Stat.CREATIVITE, Stat.BONHEUR),
        Club("theatre", "Théâtre", "🎭", Stat.CREATIVITE, Stat.AMITIE),
        Club("equitation", "Équitation", "🐴", Stat.SPORT, Stat.BONHEUR),
        Club("echecs", "Échecs", "♟️", Stat.INTELLIGENCE, Stat.AMITIE),
        Club("dessin", "Atelier de dessin", "🖌️", Stat.CREATIVITE, Stat.BONHEUR),
        Club("chorale", "Chorale", "🎤", Stat.CREATIVITE, Stat.AMITIE),
        Club("gym", "Gymnastique", "🤸", Stat.SPORT, Stat.SANTE),
    )
    fun de(id: String) = tous.first { it.id == id }
    fun progresser(v: Vie, id: String) {
        val c = tous.firstOrNull { it.id == id } ?: return
        v.change(c.stat, 3); v.change(c.stat2, 2)
    }
}

object Metiers {
    private fun s(v: Vie, vararg st: Stat) = st.sumOf { v.stat(it) } / st.size
    val tous = listOf(
        Metier("Boulanger", "Boulangère", "🥖", 0, 1800, { s(it, Stat.CREATIVITE, Stat.SANTE) }),
        Metier("Vendeur", "Vendeuse", "🛍️", 0, 1600, { s(it, Stat.AMITIE) }),
        Metier("Jardinier", "Jardinière", "🌷", 0, 1600, { s(it, Stat.SANTE, Stat.BONHEUR) }),
        Metier("Footballeur professionnel", "Footballeuse professionnelle", "⚽", 0, 5000, { if ("foot" in it.clubs) s(it, Stat.SPORT) + 15 else s(it, Stat.SPORT) - 30 }),
        Metier("Artiste peintre", "Artiste peintre", "🎨", 0, 1700, { s(it, Stat.CREATIVITE) }),
        Metier("Musicien", "Musicienne", "🎵", 0, 2000, { if (it.clubs.any { c -> c in setOf("piano", "guitare", "chorale") }) s(it, Stat.CREATIVITE) + 10 else s(it, Stat.CREATIVITE) - 20 }),
        Metier("Fleuriste", "Fleuriste", "💐", 1, 1800, { s(it, Stat.CREATIVITE, Stat.AMITIE) }),
        Metier("Coiffeur", "Coiffeuse", "💇", 1, 1800, { s(it, Stat.CREATIVITE, Stat.AMITIE) }),
        Metier("Pompier", "Pompière", "🚒", 1, 2200, { s(it, Stat.SPORT, Stat.SANTE) }),
        Metier("Chef cuisinier", "Cheffe cuisinière", "👩‍🍳", 1, 2400, { s(it, Stat.CREATIVITE) + if ("cuisine" in it.flags) 10 else 0 }),
        Metier("Mécanicien", "Mécanicienne", "🔧", 1, 2000, { s(it, Stat.INTELLIGENCE, Stat.SPORT) }),
        Metier("Danseur", "Danseuse", "💃", 1, 2100, { if ("danse" in it.clubs) s(it, Stat.SPORT, Stat.CREATIVITE) + 15 else s(it, Stat.SPORT, Stat.CREATIVITE) - 20 }),
        Metier("Infirmier", "Infirmière", "🩺", 1, 2300, { s(it, Stat.AMITIE, Stat.INTELLIGENCE) }),
        Metier("Maître d'école", "Maîtresse d'école", "🍎", 2, 2300, { s(it, Stat.AMITIE, Stat.INTELLIGENCE) }),
        Metier("Vétérinaire", "Vétérinaire", "🐶", 2, 3500, { s(it, Stat.INTELLIGENCE) + if (it.animaux.isNotEmpty()) 10 else 0 }),
        Metier("Médecin", "Médecin", "👩‍⚕️", 2, 4500, { s(it, Stat.INTELLIGENCE, Stat.SANTE) }),
        Metier("Astronaute", "Astronaute", "🚀", 2, 6000, { if (it.stat(Stat.INTELLIGENCE) > 75 && it.stat(Stat.SPORT) > 65) 95 else 10 }),
        Metier("Architecte", "Architecte", "🏛️", 2, 3800, { s(it, Stat.INTELLIGENCE, Stat.CREATIVITE) }),
        Metier("Scientifique", "Scientifique", "🔬", 2, 3400, { s(it, Stat.INTELLIGENCE) }),
        Metier("Informaticien", "Informaticienne", "💻", 2, 3600, { s(it, Stat.INTELLIGENCE) }),
        Metier("Journaliste", "Journaliste", "📰", 2, 2800, { s(it, Stat.AMITIE, Stat.CREATIVITE) }),
        Metier("Pilote d'avion", "Pilote d'avion", "✈️", 2, 5000, { s(it, Stat.INTELLIGENCE, Stat.SPORT) }),
    )
}

object Activites {
    private fun clubAct(c: Clubs.Club, ages: IntRange) = Activite("club:${c.id}", "S'inscrire : ${c.nom}", c.emoji, ages, club = true,
        si = { v -> v.clubs.size < 2 && c.id !in v.clubs }) {
        s(c.stat, 6); s(c.stat2, 3); bonheur(3)
        "Tu t'inscris au club de ${c.nom.lowercase()} ! Tu vas y aller toutes les semaines."
    }

    val toutes: List<Activite> = listOf(
        // bébé
        Activite("babiller", "Babiller", "👶", 0..2) { intel(3); bonheur(2); "Tu fais « ba-ba-ba » et « gou-gou ». Tout le monde trouve ça adorable !" },
        Activite("hochet", "Jouer avec le hochet", "🪇", 0..2) { crea(2); bonheur(3); "Tu secoues ton hochet très fort. Quelle musique !" },
        Activite("sieste", "Faire une grosse sieste", "😴", 0..2) { sante(4); "Une longue sieste toute douce. Tu te réveilles en pleine forme." },
        Activite("cubes", "Empiler des cubes", "🧱", 1..4) { intel(3); crea(2); un("Ta tour fait 5 cubes de haut ! Record !", "Boum ! La tour tombe… et tu ris aux éclats.") },
        // petits
        Activite("dessiner", "Dessiner", "🖍️", 3..17) { crea(5); bonheur(2); un("Tu dessines une maison avec un grand soleil.", "Tu dessines toute ta famille, même le chat !", "Tu inventes un monstre très gentil avec six bras.", "Tu fais un arc-en-ciel immense.") },
        Activite("parc", "Aller au parc", "🛝", 3..12) { sport(4); sante(3); bonheur(3); un("Tu fais du toboggan au moins vingt fois !", "Tu montes tout en haut de la cage à grimper.", "Tu fais de la balançoire jusqu'au ciel.") },
        Activite("histoire", "Écouter une histoire", "📖", 3..6) { intel(4); bonheur(2); un("L'histoire du petit loup qui avait peur du noir. Tu adores !", "Une histoire de princesse astronaute. Génial !", "Une histoire de dragon qui mange des crêpes.") },
        Activite("cabane", "Construire une cabane", "🏕️", 4..12) { crea(5); bonheur(4); "Avec des coussins et des draps, tu construis la plus belle cabane du monde." },
        Activite("lire", "Lire un livre", "📚", 6..80) { intel(5); crea(1); if (v.age < 11) un("Tu lis une BD très drôle.", "Tu lis un livre sur les dinosaures.", "Tu lis l'histoire d'un chat détective.") else un("Tu lis un roman d'aventures palpitant.", "Tu dévores un livre de science-fiction.", "Tu lis un livre sur l'espace.") },
        Activite("devoirs", "Faire ses devoirs", "📝", 6..17) { intel(4); v.flags += "devoirs:${v.age}:${v.flags.size}"; "Tu fais tes devoirs avec beaucoup d'application. Tes notes vont s'améliorer !" },
        Activite("velo", "Faire du vélo", "🚲", 5..70) { sport(5); sante(3); bonheur(2); if (v.age < 8) "Tu fais du vélo… sans les petites roues !" else "Une belle balade à vélo au grand air." },
        Activite("dessinanime", "Regarder un dessin animé", "📺", 3..12) { bonheur(5); intel(-1); "Tu regardes ton dessin animé préféré, bien installé${ee} dans le canapé." },
        Activite("cuisine", "Faire un gâteau", "🧁", 5..80) { crea(4); bonheur(4); flag("cuisine"); un("Un gâteau au chocolat ! Miam !", "Des crêpes ! La première est ratée, mais les autres sont parfaites.", "Des cookies tout chauds.") },
        Activite("jardin", "Jardiner", "🌱", 5..80) { sante(3); crea(2); bonheur(2); un("Tu plantes des graines de tomates.", "Tu arroses les fleurs du jardin.", "Tu trouves un gros ver de terre !") },
        Activite("musee", "Visiter un musée", "🏛️", 7..80) { intel(5); crea(3); un("Au musée d'histoire naturelle, tu vois un squelette de dinosaure géant !", "Au musée, tu admires des tableaux très anciens.", "Au musée des sciences, tu fais plein d'expériences.") },
        Activite("biblio", "Aller à la bibliothèque", "🏫", 6..80) { intel(4); bonheur(1); "Tu empruntes une pile de livres à la bibliothèque." },
        Activite("piscine", "Aller à la piscine", "🏊", 5..80) { sport(5); sante(2); bonheur(3); "Plouf ! Tu nages et tu sautes du plongeoir." },
        Activite("jeux", "Jouer à un jeu de société", "🎲", 5..80) { intel(2); bonheur(4); amitie(2); un("Tu gagnes au Monopoly !", "Une partie de Uno très drôle.", "Tu perds aux petits chevaux… mais tu ris quand même.") },
        Activite("benevole", "Aider une association", "💛", 12..80) { amitie(5); bonheur(4); un("Tu aides à distribuer des repas.", "Tu nettoies la plage avec une association.", "Tu promènes les chiens du refuge.") },
        Activite("coder", "Apprendre à coder", "💻", 10..60) { intel(6); crea(2); "Tu crées ton premier petit jeu vidéo sur l'ordinateur !" },
        Activite("babysitting", "Faire du baby-sitting", "🧸", 15..20) { argent(30); amitie(2); "Tu gardes les enfants des voisins et tu gagnes 30 € !" },
        Activite("sport", "Faire du sport", "🏃", 18..75) { sport(5); sante(4); "Une bonne séance de sport. Tu te sens en forme !" },
        Activite("travailDur", "Travailler dur", "💼", 18..63, si = { it.metier != null }) { intel(2); bonheur(-1); if (chance(30)) { v.salaire += 100; "Ton chef remarque tes efforts : ton salaire augmente de 100 € !" } else "Tu travailles beaucoup cette année. Tu es ${fiere} de toi." },
        Activite("vacances", "Partir en vacances", "🏖️", 18..80, prix = 800) { bonheur(10); sante(3); un("Une semaine à la mer en Bretagne !", "Des vacances à la montagne, dans les Alpes.", "Un voyage à Rome ! Tu manges des glaces tous les jours.", "Un voyage au Japon ! Incroyable !") },
        Activite("langue", "Apprendre une langue", "🗣️", 12..80) { intel(5); un("Tu apprends l'anglais : « Hello, my name is $moi! »", "Tu apprends l'espagnol : « ¡Hola, amigos! »", "Tu apprends le japonais : « Konnichiwa ! »") },
        Activite("maison", "Acheter une maison", "🏡", 25..70, prix = 20000, si = { "maison" !in it.flags }) { flag("maison"); bonheur(15); "Tu achètes ta maison ! Avec un jardin et une grande cuisine." },
    ) + Clubs.tous.map { clubAct(it, 5..60) }
}

object Relations {
    private fun gentil(p: Perso) = Trait.GENTIL in p.traits
    fun pour(v: Vie, p: Perso): List<Interaction> {
        val age = v.age
        val res = mutableListOf<Interaction>()
        res += Interaction("parler", "Discuter", "💬") {
            rel("x", 6); amitie(1)
            val x = p("x")
            when {
                Trait.DROLE in x.traits -> "${x.prenom} te raconte une blague tellement drôle que tu pleures de rire !"
                Trait.CURIEUX in x.traits -> "Avec ${x.prenom}, vous parlez des étoiles et des volcans. Passionnant !"
                Trait.BAVARD in x.traits -> "${x.prenom} parle, parle, parle… mais c'est toujours intéressant !"
                else -> "Tu passes un bon moment à discuter avec ${x.prenom}."
            }
        }
        if (age < 14 || p.role == Role.AMI) res += Interaction("jouer", "Jouer ensemble", "🎈") {
            rel("x", 8); bonheur(3)
            val x = p("x")
            if (Trait.SPORTIF in x.traits) { sport(2); "Avec ${x.prenom}, vous faites une partie de foot endiablée !" }
            else if (Trait.ARTISTE in x.traits) { crea(2); "Avec ${x.prenom}, vous inventez un spectacle de marionnettes." }
            else un("Avec ${x.prenom}, vous jouez à cache-cache. Tu as trouvé la meilleure cachette !", "${x.prenom} et toi construisez un château de Lego géant.", "Vous jouez au loup avec ${x.prenom}. Quelle course !")
        }
        if (p.role.famille || age < 11) res += Interaction("calin", "Faire un câlin", "🤗") {
            rel("x", 7); bonheur(3); "Un gros câlin tout doux à ${p("x").prenom}. Ça fait du bien !"
        }
        res += Interaction("cadeau", "Offrir un cadeau", "🎁") {
            rel("x", 10); bonheur(2)
            if (age >= 18) argent(-30)
            val c = if (age < 12) un("un dessin", "un collier de pâtes", "une fleur du jardin", "un caillou tout brillant") else un("un livre", "des chocolats", "une jolie plante", "une carte que tu as écrite toi-même")
            "Tu offres $c à ${p("x").prenom}. ${if (gentil(p)) "${Il("x")} est très ému${e("x")} !" else "${Il("x")} est ravi${e("x")} !"}"
        }
        if (age >= 8) res += Interaction("sortie", "Faire une sortie", "🎬") {
            rel("x", 9); bonheur(4)
            un("Vous allez au cinéma voir un film d'animation.", "Vous allez manger une glace en ville.", "Vous allez au zoo voir les girafes.", "Vous faites une promenade en forêt.").let { "Avec ${p("x").prenom} : $it" }
        }
        if (p.role == Role.PARENT && age in 5..17) res += Interaction("aider", "Aider à la maison", "🧹") {
            rel("x", 8); amitie(1); un("Tu aides ${p("x").prenom} à mettre la table.", "Tu ranges ta chambre sans qu'on te le demande !", "Tu aides ${p("x").prenom} à faire les courses.")
        }
        if (p.role == Role.PROF && age in 3..17) res += Interaction("question", "Poser une question", "🙋") {
            rel("x", 6); intel(4); "Tu poses une question très intelligente à ${p("x").prenom}. ${Il("x")} est impressionné${e("x")} !"
        }
        if (age >= 18 && p.role.famille) res += Interaction("appeler", "Téléphoner", "📞") {
            rel("x", 8); bonheur(2); "Tu appelles ${p("x").prenom} pour prendre des nouvelles. Vous parlez pendant une heure !"
        }
        return res
    }

    fun pourAnimal(v: Vie, a: Animal): List<Interaction> {
        val espece = a.espece
        val res = mutableListOf(
            Interaction("caresser", "Faire des caresses", "🤲") { rel("animal", 8); bonheur(3); "$bete adore tes caresses !" },
            Interaction("nourrir", "Donner à manger", "🥕") { rel("animal", 6); sante(1); "$bete mange tout son repas. Miam !" },
        )
        if (espece == 0) res += Interaction("promener", "Promener", "🦮") { rel("animal", 9); sport(4); sante(2); "Une grande promenade avec $bete au parc. Il court partout !" }
        if (espece in listOf(0, 1, 3, 2)) res += Interaction("jouer", "Jouer", "🧶") { rel("animal", 8); bonheur(4); un("$bete court après une balle.", "$bete joue avec une pelote de laine.", "$bete fait des cabrioles !") }
        if (espece == 0 && v.age >= 6) res += Interaction("dresser", "Apprendre un tour", "🎪") { rel("animal", 6); intel(2); un("$bete sait maintenant donner la patte !", "$bete sait faire le beau !", "$bete rapporte la balle !") }
        return res
    }
}
