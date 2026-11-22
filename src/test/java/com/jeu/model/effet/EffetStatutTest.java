package com.jeu.model.effet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.jeu.model.combattant.Combattant;
import com.jeu.model.combattant.Stats;
import com.jeu.model.statut.TypeStatut;

public class EffetStatutTest {
    @Test
    void effetStatutUtiliseLaSourceFourniePourRafraichir() {
        Combattant lanceur = new Combattant("L", new Stats(20, 5, 3, 3, 5, 5, 5, 0), List.of()) {
        };
        Combattant cible = new Combattant("C", new Stats(20, 5, 3, 3, 5, 5, 5, 0), List.of()) {
        };
        EffetStatut effet = new EffetStatut(TypeStatut.ATK, 5, 2);

        effet.appliquer(lanceur, cible, "berserk");
        cible.finDeTour();
        effet.appliquer(lanceur, cible, "berserk");
        assertEquals(10, cible.getAtkEffective());
        cible.finDeTour();
        assertEquals(10, cible.getAtkEffective()); 
    }
}
