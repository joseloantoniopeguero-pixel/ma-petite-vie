package com.mapetitevie.app

import com.mapetitevie.moteur.*
import kotlinx.serialization.encodeToString
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

/** Vit des vies entières au hasard, et vérifie qu'on peut les sauvegarder et les relire à chaque âge. */
class VieTest {
    private fun p(id: Int, nom: String, role: Role, fille: Boolean) = Perso(id, nom, role, Apparence(fille = fille), listOf(Trait.GENTIL), role.ecart)

    @Test
    fun viesCompletesEtSauvegarde() {
        repeat(60) { k ->
            val r = Random(k)
            var v = Moteur.nouvelleVie(p(1, "Emma", Role.MOI, true), listOf(p(2, "Sophie", Role.PARENT, true), p(3, "Marc", Role.PARENT, false), p(4, "Rose", Role.PAPI, true)),
                if (k % 2 == 0) listOf(Animal(5, "Biscuit", 0, 0, 0)) else emptyList(), k.toLong() + 1)
            var pas = 0
            while (!v.finie && pas++ < 4000) {
                when (val m = v.enAttente.firstOrNull()) {
                    null -> {
                        Moteur.activites(v).firstOrNull()?.let { Moteur.faire(v, it); Moteur.ok(v) }
                        v.persos.firstOrNull()?.let { pe -> Moteur.interactions(v, pe).firstOrNull()?.let { Moteur.interagir(v, pe, it); Moteur.ok(v) } }
                        Moteur.grandir(v)
                        // sauvegarder et relire comme le ferait l'application
                        val texte = json.encodeToString(v)
                        v = json.decodeFromString<Vie>(texte)
                        assertEquals(texte, json.encodeToString(v))
                    }
                    is Moment.Nouvelle, is Moment.Resultat -> Moteur.ok(v)
                    is Moment.Choix -> Moteur.repondre(v, r.nextInt(m.options.size))
                    is Moment.Creer -> Moteur.creer(v, p(0, "Léo", m.role, r.nextBoolean()))
                    is Moment.NouvelAnimal -> Moteur.adopter(v, "Caramel", 1, 2)
                }
            }
            assertTrue("la vie $k doit arriver au bout", v.finie)
        }
    }
}
