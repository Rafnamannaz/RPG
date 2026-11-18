package com.jeu.model.combattant;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.jeu.model.statut.Statut;
import com.jeu.model.statut.TypeStatut;

class CombattantTest {

    // Combattant est abstraite ; on crée une sous-classe anonyme pour les tests.
    private Combattant creer() {
        return new Combattant("Test", new Stats(20, 5, 3, 3, 5, 5, 5, 0), List.of()) {};
    }

    @Test
    void lesStatsDeBaseNeChangentPasAvecUnBuff() {
        Combattant c = creer();
        c.appliquerStatut(new Statut("berserk", TypeStatut.ATK, 5, 2));
        assertEquals(10, c.getAtkEffective());
        assertEquals(5, c.getStats().lire(TypeStatut.ATK));
    }

    @Test
    void sourcesDifferentesSurLaMemeStatSAdditionnent() {
        Combattant c = creer();
        c.appliquerStatut(new Statut("berserk", TypeStatut.ATK, 5, 2));
        c.appliquerStatut(new Statut("benediction", TypeStatut.ATK, 2, 2));
        assertEquals(12, c.getAtkEffective());
    }

    @Test
    void lamemeSourceEtLeMemeTypeRafraichitSansEmpiler() {
        Combattant c = creer();
        c.appliquerStatut(new Statut("berserk", TypeStatut.ATK, 5, 2));
        c.finDeTour();                                                  // durée 1
        c.appliquerStatut(new Statut("berserk", TypeStatut.ATK, 5, 2)); // rafraîchit
        assertEquals(10, c.getAtkEffective());                           // pas 15
        c.finDeTour();                                                  // durée 1, encore actif
        assertEquals(10, c.getAtkEffective());
    }

    @Test
    void lamemeSourceSurDeuxTypesDifferentsCoexistent() {
        Combattant c = creer();
        c.appliquerStatut(new Statut("berserk", TypeStatut.ATK, 5, 2));
        c.appliquerStatut(new Statut("berserk", TypeStatut.DEF, 2, 2));
        assertEquals(10, c.getAtkEffective());
        assertEquals(5, c.getDefEffective());
    }

    @Test
    void finDeTourRetireSeulementLesStatutsExpires() {
        Combattant c = creer();
        c.appliquerStatut(new Statut("berserk", TypeStatut.ATK, 5, 1));
        c.appliquerStatut(new Statut("benediction", TypeStatut.ATK, 2, 2));
        c.finDeTour();
        assertEquals(7, c.getAtkEffective()); // Berserk expiré, Bénédiction encore là
        c.finDeTour();
        assertEquals(5, c.getAtkEffective());
    }

    @Test
    void valeurEffectiveNeDescendPasSousZero() {
        Combattant c = creer();
        c.appliquerStatut(new Statut("malediction", TypeStatut.ATK, -10, 2));
        assertEquals(0, c.getAtkEffective());
    }
}