package com.mapetitevie.moteur

/** Toutes les petites histoires de la vie, du bébé à la retraite. */
object Evenements {
    val tous: List<Ev> = listOf(
        // ======================= BÉBÉ (0-2) =======================
        Ev("nuit", "Une nuit agitée", "🌙", 0..2, listOf("parent"), texte = { "Il est trois heures du matin et tu n'arrives pas à dormir. ${n("parent")} vient te voir." }, options = listOf(
            o("Pleurer très fort") { rel("parent", -2); sante(-1); "Ouin ouin ! ${n("parent")} te berce jusqu'au matin… ${Il("parent")} est un peu fatigué${e("parent")} !" },
            o("Faire un grand sourire") { rel("parent", 6); bonheur(3); "Tu fais ton plus beau sourire. ${n("parent")} fond de bonheur et te chante une berceuse." },
        )),
        Ev("puree", "La purée de carottes", "🥕", 0..2, texte = { "C'est l'heure du repas. Dans l'assiette : de la purée de carottes toute orange !" }, options = listOf(
            o("Tout manger") { sante(4); bonheur(1); "Miam ! Tu manges toute la purée. Tu as même de la carotte sur le nez." },
            o("Tout recracher") { bonheur(2); sante(-1); "Pfffft ! De la purée partout sur les murs. Quel bazar… mais quel fou rire !" },
        )),
        Ev("bain", "L'heure du bain", "🛁", 0..2, listOf("parent"), texte = { "${n("parent")} te donne le bain. Il y a un petit canard jaune qui flotte." }, options = listOf(
            o("Éclabousser partout") { bonheur(4); rel("parent", 2); "Splash ! Tu éclabousses tout le monde. ${n("parent")} est trempé${e("parent")} mais rit avec toi." },
            o("Jouer avec le canard") { crea(3); "Coin coin ! Tu fais nager le canard d'un bout à l'autre de la baignoire." },
        )),
        Ev("dent", "Ta première dent", "🦷", 0..2, texte = { "Aïe ! Ta première dent est en train de pousser. Ça gratte !" }, options = listOf(
            o("Mordiller ton anneau") { sante(2); "Tu mordilles ton anneau de dentition. Ça va mieux !" },
            o("Mordre le doigt de quelqu'un") { bonheur(2); "Crac ! Tu mords un doigt… Aïe ! Mais tout le monde voit ta nouvelle petite dent." },
        )),
        Ev("berceuse", "La berceuse", "🎵", 0..2, listOf("papi"), texte = { "${n("papi")} te prend dans ses bras et te chante une vieille chanson." }, options = listOf(
            o("Écouter tranquillement") { rel("papi", 8); bonheur(3); "Tu t'endors tout doucement dans les bras de ${n("papi")}." },
            o("Taper des mains") { rel("papi", 6); crea(3); "Tu tapes des mains en rythme. ${n("papi")} dit que tu seras musicien${if (v.moi.fille) "ne" else ""} !" },
        )),
        Ev("animalbebe", "Un nouvel ami poilu", "🐾", 0..2, listOf("animal"), texte = { "$bete s'approche doucement de ton berceau pour te renifler." }, options = listOf(
            o("Lui attraper l'oreille") { rel("animal", -2); bonheur(3); "Tu attrapes l'oreille de $bete ! Il recule, un peu surpris." },
            o("Rire aux éclats") { rel("animal", 6); bonheur(4); "Tu ris aux éclats. $bete reste à côté de toi comme pour te garder." },
        )),

        // ======================= MATERNELLE (3-5) =======================
        Ev("premierjour", "Le premier jour d'école", "🏫", 3..3, listOf("parent"), texte = { "C'est ton premier jour à l'école maternelle. ${n("parent")} doit partir…" }, options = listOf(
            o("Pleurer et le retenir") { rel("parent", 3); bonheur(-3); "Tu pleures un peu… mais à midi, tu as déjà oublié ton chagrin." },
            o("Faire un bisou et courir jouer") { amitie(5); bonheur(3); "Un bisou et hop ! Tu cours vers les jeux. ${n("parent")} est très ${fier("parent")}." },
        )),
        Ev("partage", "Le camion rouge", "🚒", 3..6, listOf("ami"), texte = { "${n("ami")} veut jouer avec le camion rouge… mais c'est toi qui l'avais !" }, options = listOf(
            o("Le partager") { rel("ami", 8); amitie(5); "Vous jouez à deux avec le camion. C'est encore plus amusant !" },
            o("Le garder pour toi") { rel("ami", -6); bonheur(1); "Tu gardes le camion. ${n("ami")} boude dans un coin…" },
            o("Proposer un autre jouet") { rel("ami", 4); intel(3); "Tu proposes la grue jaune à ${n("ami")}. Bonne idée !" },
        )),
        Ev("monstre", "Le monstre sous le lit", "👾", 3..7, listOf("parent"), texte = { "Tu entends un bruit bizarre sous ton lit… Et si c'était un monstre ?" }, options = listOf(
            o("Appeler à l'aide") { rel("parent", 5); "${n("parent")} regarde sous le lit avec une lampe : c'était juste ta chaussette !" },
            o("Regarder toi-même") { s(Stat.SPORT, 1); bonheur(4); "Tu regardes avec ta lampe de poche : rien du tout ! Tu es très courageux${if (v.moi.fille) "e" else ""}." },
            o("Te cacher sous la couette") { sante(-1); "Tu dors sous la couette toute la nuit. Il fait un peu chaud !" },
        )),
        Ev("dessinmaman", "Un dessin pour la famille", "🖍️", 3..6, listOf("parent"), texte = { "À l'école, la maîtresse vous demande de faire un dessin pour quelqu'un de votre famille." }, options = listOf(
            od({ "Dessiner ${n("parent")}" }) { rel("parent", 8); crea(4); "Tu dessines ${n("parent")} avec un grand sourire. ${Il("parent")} l'accroche sur le frigo !" },
            o("Dessiner toute la famille") { crea(5); bonheur(2); "Tu dessines toute la famille, et même l'animal imaginaire que tu voudrais avoir !" },
        )),
        Ev("zoo", "La sortie au zoo", "🦒", 3..9, texte = { "Toute la classe part au zoo ! Quel animal veux-tu voir en premier ?" }, options = listOf(
            o("Les lions") { sport(1); bonheur(3); "Le lion fait un énorme ROAAAR ! Tu as un peu peur… mais c'était génial." },
            o("Les girafes") { intel(3); "La girafe mange des feuilles tout en haut de l'arbre. Elle a une langue bleue !" },
            o("Les singes") { bonheur(5); "Les singes font des grimaces. Tu leur en fais aussi. Tout le monde rit !" },
        )),
        Ev("doudou", "Le doudou perdu", "🧸", 3..6, listOf("parent"), texte = { "Oh non ! Tu ne trouves plus ton doudou. Impossible de dormir sans lui…" }, options = listOf(
            o("Chercher partout") { intel(3); "Tu cherches partout… Il était dans le panier à linge ! Ouf !" },
            od({ "Demander à ${n("parent")}" }) { rel("parent", 4); "${n("parent")} le retrouve dans la voiture. Quel soulagement !" },
        )),
        Ev("velo", "Apprendre le vélo", "🚲", 4..7, listOf("parent"), texte = { "${n("parent")} enlève les petites roues de ton vélo. Tu es prêt${ee} ?" }, options = listOf(
            o("Pédaler à fond") { sport(6); if (chance(50)) { sante(-2); "Tu pédales vite… et boum ! Un petit bobo au genou, mais tu remontes tout de suite." } else { bonheur(5); "Tu pédales tout seul${ee} jusqu'au bout de la rue ! Bravo !" } },
            o("Y aller doucement") { sport(3); rel("parent", 3); "${n("parent")} te tient par l'épaule. Petit à petit, tu y arrives !" },
        )),
        Ev("noel", "La lettre au Père Noël", "🎅", 3..9, texte = { "C'est bientôt Noël ! Tu écris ta lettre au Père Noël. Que demandes-tu ?" }, options = listOf(
            o("Un gros jouet") { bonheur(5); "Le 25 décembre, ton jouet est sous le sapin ! Tu sautes de joie." },
            o("Un cadeau pour toute la famille") { amitie(5); bonheur(3); "Tu demandes un jeu pour jouer tous ensemble. Le Père Noël trouve ça très gentil." },
            o("Un livre") { intel(5); "Tu reçois un énorme livre plein d'images. Tu le lis tous les soirs." },
        )),
        Ev("cabanepapa", "La cabane au fond du jardin", "🛖", 4..10, listOf("parent"), texte = { "${n("parent")} propose de construire une cabane avec toi ce week-end." }, options = listOf(
            o("Oui, une cabane de pirates !") { rel("parent", 8); crea(5); "Une cabane de pirates avec un drapeau ! Vous y goûtez tous les après-midis." },
            o("Plutôt une cabane de fées") { rel("parent", 8); crea(5); "Une cabane de fées avec des guirlandes et des coussins. Magique !" },
        )),
        Ev("cantine", "Les épinards de la cantine", "🥬", 3..10, texte = { "À la cantine, il y a des épinards aujourd'hui. Tout vert !" }, options = listOf(
            o("Goûter quand même") { sante(4); if (chance(50)) "Surprise : c'est bon ! Tu en reprends même un peu." else "Bof… mais au moins, tu as goûté. Bravo !" },
            o("Les cacher sous la serviette") { bonheur(2); sante(-2); "Tu caches les épinards sous ta serviette… La dame de la cantine fait les gros yeux !" },
        )),

        // ======================= PRIMAIRE (6-10) =======================
        Ev("lirehaut", "Lire devant la classe", "📖", 6..10, listOf("prof"), texte = { "${qui("prof").replaceFirstChar { it.uppercase() }} te demande de lire un texte devant toute la classe." }, options = listOf(
            o("Lire fort et bien articuler") { intel(4); rel("prof", 6); bonheur(2); "Tu lis sans te tromper ! ${n("prof")} te félicite." },
            o("Lire tout bas") { intel(2); "Tu lis un peu trop bas… « Plus fort ! » crie le fond de la classe. Mais tu y es arrivé${ee}." },
            o("Faire rire la classe") { bonheur(4); rel("prof", -3); amitie(3); "Tu lis avec des voix rigolotes. Toute la classe rit… sauf ${n("prof")} !" },
        )),
        Ev("interro", "Interro surprise !", "✍️", 6..17, listOf("prof"), poids = 8, unique = false, texte = { "${n("prof")} annonce : « Sortez une feuille, petite interrogation ! »" }, options = listOf(
            o("Te concentrer") { intel(3); v.flags += "devoirs:${v.age}:interro${v.flags.size}"; if (v.stat(Stat.INTELLIGENCE) > 55) "Tu connais toutes les réponses. Super note !" else "Tu fais de ton mieux. Ce n'est pas parfait, mais c'est bien." },
            o("Regarder la copie du voisin") { rel("prof", -8); bonheur(-3); "${n("prof")} te voit ! Zéro et un mot dans le carnet… La prochaine fois, tu réviseras !" },
        )),
        Ev("dispute", "Une dispute", "😤", 6..14, listOf("ami"), texte = { "${n("ami")} a dit un secret que tu lui avais confié. Tu es très fâché${ee} !" }, options = listOf(
            o("Lui dire ce que tu ressens") { rel("ami", 6); amitie(4); "Tu lui expliques calmement. ${n("ami")} s'excuse. Vous êtes toujours amis !" },
            o("Ne plus lui parler") { rel("ami", -10); bonheur(-3); "Vous ne vous parlez plus pendant une semaine. C'est long…" },
            o("Lui pardonner tout de suite") { rel("ami", 8); bonheur(2); "Tu pardonnes. ${n("ami")} promet de ne plus jamais recommencer." },
        )),
        Ev("nouveaueleve", "Le nouvel élève", "🆕", 6..14, texte = { "Un nouvel élève arrive dans ta classe. Il ne connaît personne et reste tout seul à la récré." }, options = listOf(
            o("Aller lui parler") { amitie(6); bonheur(3); "Tu vas le voir et tu l'invites à jouer. Il a l'air tellement content !" },
            o("Rester avec tes copains") { "Tu restes avec tes copains. Le lendemain, quelqu'un d'autre est allé lui parler." },
        )),
        Ev("classeverte", "La classe verte", "🏞️", 7..10, texte = { "Toute la classe part une semaine à la campagne, sans les parents ! Il faut faire ta valise." }, options = listOf(
            o("Partir à l'aventure !") { bonheur(6); amitie(5); sport(3); "Une semaine incroyable : randonnée, ferme, veillée… Tu as même vu une chouette !" },
            o("Avoir un peu peur") { bonheur(3); amitie(3); "Le premier soir, tu as le cœur serré. Mais très vite, tu t'amuses comme jamais." },
        )),
        Ev("petitesouris", "La petite souris", "🐭", 6..8, texte = { "Ta dent de lait est tombée ! Tu la mets sous ton oreiller…" }, options = listOf(
            o("Faire semblant de dormir") { bonheur(2); if (chance(50)) "Tu t'endors avant d'avoir vu la souris… mais au matin, il y a une pièce !" else "Tu t'endors… et au réveil, une pièce brille sous l'oreiller !" },
            o("Écrire un mot à la souris") { crea(4); bonheur(2); "Tu écris « Merci petite souris ». Le lendemain, elle t'a répondu avec une toute petite écriture !" },
        )),
        Ev("kermesse", "La kermesse de l'école", "🎪", 6..10, texte = { "C'est la kermesse ! Il y a plein de stands. Où vas-tu ?" }, options = listOf(
            o("La pêche aux canards") { bonheur(4); "Tu pêches un canard gagnant : tu repars avec une peluche !" },
            o("Le maquillage") { crea(4); bonheur(2); un("Tu te fais maquiller en tigre. Grrr !", "Tu te fais maquiller en papillon. Magnifique !") },
            o("La course en sac") { sport(5); if (chance(40)) "Tu gagnes la course en sac ! Médaille d'or !" else "Tu tombes trois fois… mais tu franchis la ligne en riant." },
        )),
        Ev("spectacle", "Le spectacle de fin d'année", "🎭", 4..10, listOf("parent"), texte = { "Tu as un rôle dans le spectacle de l'école ! ${n("parent")} est assis${e("parent")} au premier rang." }, options = listOf(
            o("Jouer avec tout ton cœur") { crea(5); bonheur(4); rel("parent", 4); "Tout le monde applaudit très fort ! ${n("parent")} filme tout." },
            o("Oublier ton texte… et improviser") { crea(6); "Tu oublies ton texte, alors tu inventes. Le public adore !" },
        )),
        Ev("portemonnaie", "Un porte-monnaie par terre", "👛", 6..17, texte = { "Dans la rue, tu trouves un porte-monnaie avec un peu d'argent dedans." }, options = listOf(
            o("Le rapporter") { amitie(4); bonheur(4); "Tu le rapportes à la boulangerie. La dame qui l'avait perdu te remercie de tout son cœur !" },
            o("Le garder") { bonheur(-3); "Tu le gardes… mais tu n'arrêtes pas d'y penser. Ce n'est pas une bonne sensation." },
        )),
        Ev("neige", "Il neige !", "❄️", 3..14, unique = false, poids = 5, texte = { "Ce matin, tout est blanc dehors : il a neigé !" }, options = listOf(
            o("Faire un bonhomme de neige") { crea(4); bonheur(4); "Un bonhomme de neige avec une carotte pour le nez et une écharpe !" },
            o("Bataille de boules de neige") { sport(4); amitie(3); bonheur(3); "Une bataille géante ! Tu as de la neige jusque dans le cou." },
            o("Faire de la luge") { sport(3); bonheur(5); "Tu dévales la colline en luge. Encore ! Encore !" },
        )),
        Ev("anniversaireami", "L'anniversaire de ton ami", "🎉", 5..13, listOf("ami"), unique = false, poids = 6, texte = { "${n("ami")} t'invite à son anniversaire ! Quel cadeau vas-tu lui offrir ?" }, options = listOf(
            o("Un cadeau fait main") { crea(4); rel("ami", 8); "Tu lui fabriques un bracelet. ${n("ami")} le porte tout de suite !" },
            o("Un jeu pour jouer ensemble") { rel("ami", 6); amitie(3); "Vous jouez au jeu pendant toute la fête !" },
        )),
        Ev("perdu", "Au supermarché", "🛒", 4..8, listOf("parent"), texte = { "Au supermarché, tu regardais les jouets… et tu ne vois plus ${n("parent")} !" }, options = listOf(
            o("Aller voir une caissière") { intel(4); rel("parent", 3); "La caissière appelle au micro. ${n("parent")} arrive en courant et te serre fort." },
            o("Rester sur place") { intel(3); "Tu restes bien sagement où tu es. ${n("parent")} revient te chercher très vite." },
        )),
        Ev("piscinecours", "La piscine avec l'école", "🏊", 6..9, texte = { "Aujourd'hui, piscine ! Le maître-nageur te demande de sauter dans le grand bain." }, options = listOf(
            o("Sauter !") { sport(5); bonheur(3); "Plouf ! Tu sautes et tu remontes tout seul${ee}. Tu sais nager !" },
            o("Descendre par l'échelle") { sport(3); "Tu descends doucement par l'échelle. La prochaine fois, tu sauteras !" },
        )),
        Ev("expose", "Ton premier exposé", "🗺️", 8..12, listOf("prof"), texte = { "${n("prof")} te demande de préparer un exposé. Sur quel sujet ?" }, options = listOf(
            o("Les volcans") { intel(5); "Ton exposé sur les volcans est explosif ! Tu as fait une maquette qui crache de la mousse." },
            o("Les dauphins") { intel(5); "Tu apprends que les dauphins dorment avec un œil ouvert. Toute la classe est fascinée." },
            o("L'espace") { intel(5); crea(2); "Tu fabriques un système solaire avec des balles. ${n("prof")} te met une super note !" },
        )),
        Ev("devoirsoublies", "Les devoirs oubliés", "😬", 6..14, listOf("prof"), texte = { "Oups ! Tu as oublié de faire tes devoirs de maths. Le cours commence dans cinq minutes." }, options = listOf(
            o("Le dire honnêtement") { rel("prof", 3); "Tu avoues ton oubli. ${n("prof")} apprécie ta franchise et te laisse jusqu'à demain." },
            o("Les faire vite dans la cour") { intel(2); "Tu les fais en vitesse sur un banc. C'est un peu brouillon, mais c'est fait !" },
        )),
        Ev("cartes", "La collection de cartes", "🃏", 7..12, listOf("ami"), texte = { "${n("ami")} a une carte très rare que tu cherches depuis longtemps. ${Il("ami")} propose un échange." }, options = listOf(
            o("Échanger") { rel("ami", 5); bonheur(5); "Ta collection est enfin complète ! Merci ${n("ami")} !" },
            o("Garder tes cartes") { "Tu gardes tes cartes. Ta collection attendra encore un peu." },
        )),
        Ev("chienvoisin", "Le chien du voisin", "🐕", 5..12, texte = { "Le chien du voisin s'est échappé ! Il court dans la rue." }, options = listOf(
            o("L'appeler doucement") { amitie(3); bonheur(4); "Le chien vient vers toi en remuant la queue. Le voisin te remercie avec des bonbons !" },
            o("Prévenir un adulte") { intel(3); "Tu préviens un adulte, qui rattrape le chien. Bonne idée !" },
        )),
        Ev("gateau", "Le gâteau pour Mamie", "🎂", 5..14, listOf("papi"), texte = { "C'est bientôt l'anniversaire de ${n("papi")}. Tu veux lui faire une surprise." }, options = listOf(
            o("Préparer un gâteau") { crea(4); rel("papi", 10); flag("cuisine"); "Le gâteau est un peu penché, mais ${n("papi")} dit que c'est le meilleur de sa vie !" },
            o("Lui écrire un poème") { crea(5); rel("papi", 10); "Tu lui lis ton poème. ${n("papi")} a les larmes aux yeux." },
        )),
        Ev("frerejouets", "Touche pas à mes affaires !", "🧸", 4..14, listOf("fratrie"), texte = { "${n("fratrie")} a pris tes affaires sans demander !" }, options = listOf(
            o("Lui expliquer gentiment") { rel("fratrie", 6); amitie(3); "Tu lui expliques qu'il faut demander. ${n("fratrie")} te fait un câlin pour s'excuser." },
            o("Crier très fort") { rel("fratrie", -5); bonheur(-2); "Tout le monde a entendu… Vous êtes privés de dessert tous les deux !" },
            o("Jouer ensemble") { rel("fratrie", 9); bonheur(3); "Finalement, vous jouez ensemble. C'est encore mieux !" },
        )),
        Ev("animalbetise", "La grosse bêtise", "🐾", 2..70, listOf("animal"), unique = false, poids = 6, texte = { "$bete a fait une grosse bêtise : il a renversé le pot de fleurs du salon !" }, options = listOf(
            o("Le gronder gentiment") { rel("animal", 1); "Tu le grondes gentiment. $bete baisse les oreilles… puis te fait un câlin." },
            o("Nettoyer ensemble") { rel("animal", 4); "Tu nettoies pendant que $bete te regarde. Quel complice !" },
            o("Prendre une photo") { bonheur(4); crea(2); "Tu prends une photo trop drôle de $bete plein de terre !" },
        )),
        Ev("veto", "Chez le vétérinaire", "🩺", 3..80, listOf("animal"), poids = 5, texte = { "$bete ne mange plus beaucoup. Il faut aller chez le vétérinaire." }, options = listOf(
            o("Le rassurer pendant la visite") { rel("animal", 8); intel(2); "Tu le caresses pendant la visite. Ce n'était qu'un petit mal de ventre !" },
            o("Poser plein de questions") { intel(5); "Tu poses plein de questions au vétérinaire. Peut-être que tu feras ce métier plus tard ?" },
        )),

        // ======================= COLLÈGE (11-14) =======================
        Ev("perdu6e", "Le collège, c'est grand !", "🗺️", 11..11, texte = { "Le collège est immense ! Tu ne trouves pas la salle de musique et la sonnerie a déjà sonné." }, options = listOf(
            o("Demander à un grand") { amitie(4); "Un élève de 3e t'accompagne gentiment. Tu arrives juste à temps !" },
            o("Chercher tout seul") { intel(3); "Tu trouves la salle… avec cinq minutes de retard. Le professeur sourit : « Bienvenue au collège ! »" },
        )),
        Ev("moquerie", "Une moquerie", "🛡️", 11..17, texte = { "Dans la cour, des élèves se moquent d'un camarade à cause de ses lunettes." }, options = listOf(
            o("Le défendre") { amitie(6); bonheur(3); "Tu dis : « Arrêtez, ce n'est pas drôle ! » Les autres partent. Ton camarade te remercie." },
            o("Prévenir un surveillant") { intel(3); amitie(3); "Le surveillant intervient. Tu as bien fait de ne pas laisser faire." },
            o("Ne rien faire") { bonheur(-4); "Tu ne fais rien… et tu y repenses toute la soirée. La prochaine fois, tu agiras." },
        )),
        Ev("delegue", "L'élection des délégués", "🗳️", 11..17, texte = { "On élit les délégués de classe. Tu te présentes ?" }, options = listOf(
            o("Oui, je me présente !") { if (v.stat(Stat.AMITIE) > 55 || chance(40)) { amitie(6); bonheur(5); "Tu es élu${ee} délégué${ee} ! Toute la classe compte sur toi." } else { amitie(2); "Tu n'es pas élu${ee} cette fois, mais tu as fait un super discours." } },
            o("Non, je vote pour quelqu'un d'autre") { amitie(2); "Tu votes pour la personne qui te semble la plus juste." },
        )),
        Ev("voyageanglais", "Le voyage en Angleterre", "🇬🇧", 12..14, texte = { "Ta classe part une semaine à Londres ! Tu vas dormir dans une famille anglaise." }, options = listOf(
            o("Parler anglais tout le temps") { intel(6); amitie(3); "« Hello! Thank you very much! » Tu progresses énormément." },
            o("Goûter la cuisine anglaise") { bonheur(3); sante(1); "Des haricots au petit-déjeuner ! C'est… surprenant !" },
        )),
        Ev("telephone", "Ton premier téléphone", "📱", 11..14, listOf("parent"), texte = { "${n("parent")} t'offre ton premier téléphone, mais avec des règles." }, options = listOf(
            o("Respecter les règles") { rel("parent", 6); sante(2); "Pas de téléphone à table ni la nuit. ${n("parent")} te fait confiance !" },
            o("Jouer toute la nuit") { sante(-5); intel(-2); rel("parent", -5); "Tu joues jusqu'à minuit… Le lendemain, tu t'endors en classe !" },
        )),
        Ev("passion", "Une nouvelle passion", "🌟", 10..16, texte = { "Tu découvres quelque chose qui te passionne vraiment !" }, options = listOf(
            o("L'astronomie") { intel(6); "Tu passes des soirées à regarder les étoiles. Tu connais toutes les constellations !" },
            o("La photographie") { crea(6); "Tu prends des photos de tout : les fleurs, les nuages, les chats du quartier…" },
            o("La cuisine") { crea(5); flag("cuisine"); "Tu cuisines pour toute la famille. Ta spécialité : les lasagnes !" },
            o("La nature") { sante(3); intel(3); "Tu observes les oiseaux et les insectes. Tu as même un carnet de nature." },
        )),
        Ev("exposegroupe", "L'exposé en groupe", "👥", 11..17, listOf("ami"), texte = { "Tu dois faire un exposé avec ${n("ami")}. Mais ${il("ami")} ne fait rien…" }, options = listOf(
            o("Lui en parler") { rel("ami", 4); amitie(3); "Tu lui parles franchement. ${n("ami")} se met au travail. L'exposé est super !" },
            o("Tout faire toi-même") { intel(5); bonheur(-2); rel("ami", -2); "Tu fais tout. La note est bonne, mais tu es épuisé${ee}." },
        )),
        Ev("argentpoche", "L'argent de poche", "💶", 10..15, listOf("parent"), texte = { "${n("parent")} te propose de l'argent de poche si tu aides à la maison." }, options = listOf(
            o("Accepter et économiser") { argent(50); intel(2); rel("parent", 4); "Tu aides tous les week-ends et tu mets tout de côté !" },
            o("Accepter et dépenser en bonbons") { argent(10); bonheur(4); sante(-2); "Tu achètes plein de bonbons. Miam… mais ton ventre n'est pas content." },
        )),
        Ev("chorale", "Le concours de talents", "🎤", 9..17, texte = { "Le collège organise un concours de talents. Tu participes ?" }, options = listOf(
            o("Chanter") { crea(5); bonheur(4); if (chance(35)) "Tu gagnes le concours ! Tout le monde t'applaudit." else "Tu chantes avec cœur. Tu es ${fiere} d'avoir osé !" },
            o("Faire des tours de magie") { crea(5); amitie(3); "Ta carte disparaît… et réapparaît dans la poche du principal ! Succès total." },
            o("Regarder les autres") { amitie(2); "Tu encourages tes amis depuis le public." },
        )),

        // ======================= LYCÉE (15-17) =======================
        Ev("orientationlycee", "Que veux-tu faire plus tard ?", "🧭", 15..17, listOf("prof"), texte = { "${n("prof")} te demande à quel métier tu rêves." }, options = listOf(
            o("Soigner les gens ou les animaux") { intel(4); "${n("prof")} te conseille de bien travailler les sciences." },
            o("Créer des choses") { crea(5); "${n("prof")} te parle d'écoles d'art et de design." },
            o("Je ne sais pas encore") { bonheur(2); "« C'est normal, tu as le temps ! » te rassure ${n("prof")}." },
        )),
        Ev("concert", "Ton premier concert", "🎸", 15..20, listOf("ami"), texte = { "${n("ami")} a deux places pour le concert de ton groupe préféré !" }, options = listOf(
            o("Y aller !") { bonheur(8); rel("ami", 8); "Une soirée inoubliable ! Tu chantes jusqu'à ne plus avoir de voix." },
            o("Réviser à la place") { intel(4); rel("ami", -3); "Tu révises… mais ${n("ami")} t'envoie plein de vidéos du concert." },
        )),
        Ev("stress", "Le stress des examens", "😰", 15..18, texte = { "Les examens approchent et tu es très stressé${ee}." }, options = listOf(
            o("Faire un planning de révisions") { intel(5); sante(1); "Un peu chaque jour, et ça passe tout seul !" },
            o("Faire du sport pour se détendre") { sport(4); sante(3); "Une bonne course et la tête est plus légère." },
            o("En parler à ta famille") { bonheur(4); "Ta famille te rassure : « On est fiers de toi quoi qu'il arrive. »" },
        )),
        Ev("conduite", "La conduite accompagnée", "🚗", 16..19, listOf("parent"), texte = { "${n("parent")} t'apprend à conduire. Tu démarres…" }, options = listOf(
            o("Rouler très prudemment") { intel(3); rel("parent", 5); "Tu roules doucement. ${n("parent")} est rassuré${e("parent")} !" },
            o("Caler trois fois") { bonheur(2); rel("parent", 3); "La voiture cale, cale et recale… Vous éclatez de rire tous les deux." },
        )),

        // ======================= ADULTE =======================
        Ev("entretien", "L'entretien d'embauche", "🤝", 18..30, si = { it.metier == null && it.etudes != null }, texte = { "Tu passes un entretien pour un petit job d'été. Le patron te demande : « Pourquoi vous ? »" }, options = listOf(
            o("Parler de tes qualités") { amitie(3); argent(400); "« Vous êtes engagé${ee} ! » Tu gagnes 400 € cet été." },
            o("Faire une blague") { bonheur(3); if (chance(50)) { argent(400); "Le patron rit : « J'aime votre humour, vous êtes engagé${ee} ! »" } else "Le patron ne rit pas… Tant pis, tu trouveras autre chose !" },
        )),
        Ev("collegue", "Un nouveau collègue", "👔", 20..63, si = { it.metier != null }, texte = { "Un nouveau collègue arrive au travail. Il a l'air perdu." }, options = listOf(
            o("L'aider à s'installer") { amitie(5); bonheur(2); "Tu lui montres tout. Vous devenez de bons collègues !" },
            o("Continuer ton travail") { intel(2); "Tu restes concentré${ee} sur ton travail." },
        )),
        Ev("projet", "Le grand projet", "🚀", 22..63, si = { it.metier != null }, unique = false, poids = 6, texte = { "Ton chef te propose un projet très important… mais difficile." }, options = listOf(
            o("Relever le défi") { intel(4); if (chance(60)) { v.salaire += 150; bonheur(5); "Réussite totale ! Ton salaire augmente de 150 €." } else { bonheur(-2); "C'était très dur, mais tu as beaucoup appris." } },
            o("Refuser poliment") { sante(2); "Tu préfères garder du temps pour toi. C'est important aussi !" },
        )),
        Ev("demenagement", "Un déménagement", "📦", 22..50, texte = { "Tu trouves un appartement plus grand avec un balcon. Tu déménages ?" }, options = listOf(
            o("Oui, on déménage !") { bonheur(6); argent(-500); "Des cartons partout… mais quelle joie d'avoir un balcon fleuri !" },
            o("Non, je reste ici") { argent(200); "Tu restes et tu économises un peu d'argent." },
        )),
        Ev("marathon", "Le marathon de Paris", "🏅", 20..60, texte = { "Tes amis t'inscrivent au marathon de Paris : 42 kilomètres !" }, options = listOf(
            o("S'entraîner et courir") { sport(8); sante(5); if (v.stat(Stat.SPORT) > 50) "Tu franchis la ligne d'arrivée ! Médaille !" else "Tu termines en marchant, mais tu termines ! Bravo !" },
            o("Encourager au bord de la route") { amitie(4); "Tu encourages les coureurs avec une pancarte rigolote." },
        )),
        Ev("visitparents", "Le repas de famille", "🍲", 20..60, listOf("parent"), unique = false, poids = 6, texte = { "${n("parent")} t'invite pour un grand repas de famille dimanche." }, options = listOf(
            o("Y aller avec un dessert") { rel("parent", 10); bonheur(5); "Une tarte aux pommes et des histoires de quand tu étais petit${ee}. Que de rires !" },
            o("Proposer un autre jour") { rel("parent", -2); "Tu es trop occupé${ee}. ${n("parent")} comprend, mais aurait aimé te voir." },
        )),
        Ev("adopteradulte", "Un animal au refuge", "🐕", 20..70, si = { it.animaux.size < 2 }, texte = { "En passant devant le refuge, un petit chien te regarde avec des yeux tout tristes." }, options = listOf(
            o("L'adopter") { bonheur(8); v.flags += "veutAnimal"; "Tu décides d'adopter un compagnon !" },
            o("Faire un don au refuge") { argent(-50); amitie(3); "Tu fais un don pour aider les animaux du refuge." },
        )),
        Ev("voyagemonde", "Le voyage de tes rêves", "🌍", 25..75, texte = { "Tu as enfin l'occasion de faire le voyage de tes rêves ! Où vas-tu ?" }, options = listOf(
            o("Le Japon") { bonheur(8); crea(3); argent(-1500); "Les temples, les cerisiers en fleurs et les sushis. Magnifique !" },
            o("Le Canada") { bonheur(8); sport(3); argent(-1200); "Des forêts immenses, des lacs et même un élan au bord de la route !" },
            o("Le Sénégal") { bonheur(8); amitie(3); argent(-1000); "Des couleurs, de la musique et des gens si accueillants !" },
            o("Rester en France et visiter la Bretagne") { bonheur(6); argent(-400); "Des crêpes, la mer et des phares. Parfait !" },
        )),
        Ev("ami30", "La fête surprise", "🥳", 29..31, listOf("ami"), texte = { "${n("ami")} organise une fête surprise pour tes 30 ans !" }, options = listOf(
            o("Faire semblant de ne rien savoir") { bonheur(6); rel("ami", 8); "Tu savais déjà… mais tu fais « Ooooh ! ». ${n("ami")} est ravi${e("ami")}." },
            o("Danser toute la nuit") { bonheur(8); sport(2); "Tu danses jusqu'au bout de la nuit. Quelle fête !" },
        )),
        Ev("voisinage", "La fête des voisins", "🏘️", 18..80, unique = false, poids = 5, texte = { "C'est la fête des voisins dans ton immeuble. Tu y vas ?" }, options = listOf(
            o("Oui, avec un plat") { amitie(5); bonheur(3); "Tu fais connaissance avec tout le monde. La voisine du 3e fait des gâteaux incroyables !" },
            o("Non, soirée tranquille") { sante(2); "Tu passes une soirée tranquille avec un bon livre." },
        )),
        Ev("jardinretraite", "Le potager", "🥕", 60..80, texte = { "Tu décides de faire un grand potager." }, options = listOf(
            o("Planter des tomates") { sante(4); bonheur(4); "Tes tomates sont les plus rouges du quartier !" },
            o("Planter des fleurs") { crea(4); bonheur(4); "Ton jardin devient le plus beau de la rue. Les abeilles adorent !" },
        )),
        Ev("transmettre", "Raconter tes souvenirs", "📸", 55..80, texte = { "Des enfants du quartier te demandent comment c'était « dans le temps »." }, options = listOf(
            o("Raconter ton enfance") { bonheur(6); amitie(4); "Tu racontes tes souvenirs d'école. Les enfants n'en reviennent pas !" },
            o("Montrer de vieilles photos") { crea(3); bonheur(5); "Vous regardez les vieilles photos ensemble en riant." },
        )),
        Ev("petitbobo", "Un petit rhume", "🤧", 3..80, unique = false, poids = 4, texte = { "Atchoum ! Tu as attrapé un rhume." }, options = listOf(
            o("Rester au lit et boire de la soupe") { sante(4); "Après deux jours au chaud, tu es guéri${ee} !" },
            o("Faire comme si de rien n'était") { sante(-4); "Tu tousses toute la semaine… La prochaine fois, tu te reposeras !" },
        )),
    )
}
