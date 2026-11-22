package com.jeu.model.effet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.jeu.model.combattant.Combattant;
import com.jeu.model.combattant.Stats;
import com.jeu.model.statut.Statut;
import com.jeu.model.statut.TypeDegats;
import com.jeu.model.statut.TypeStatut;

public class EffetSoinTest {
    @Test
    void soinAjouteUnPourcentageDeLINTDuLanceur() {
        Combattant lanceur = new Combattant("L", new Stats(20, 5, 3, 3, 10, 5, 5, 0), List.of()) {
        };
        Combattant cible = new Combattant("C", new Stats(30, 5, 3, 3, 5, 5, 5, 0), List.of()) {
        };
        cible.getStats().recevoirDegats(20, TypeDegats.BRUTE); // il reste 10 PV
        new EffetSoin(5, 50).appliquer(lanceur, cible, "test");
        assertEquals(20, cible.getStats().getPvActuel()); // 5 + 50% de 10 = 10 soignés
    }

    @Test
    void soinUtiliseLINTEffectiveDuLanceurNPasLaBase() {
        Combattant lanceur = new Combattant("L", new Stats(20, 5, 3, 3, 10, 5, 5, 0), List.of()) {
        };
        lanceur.appliquerStatut(new Statut("benediction", TypeStatut.INT, 4, 2)); // INT effective = 14
        Combattant cible = new Combattant("C", new Stats(30, 5, 3, 3, 5, 5, 5, 0), List.of()) {
        };
        cible.getStats().recevoirDegats(20, TypeDegats.BRUTE); // 10 PV
        new EffetSoin(5, 50).appliquer(lanceur, cible, "test");
        assertEquals(22, cible.getStats().getPvActuel()); // 5 + 50 % de 14 = 7 soignés
    }
}
