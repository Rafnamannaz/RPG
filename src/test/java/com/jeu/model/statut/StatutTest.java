package com.jeu.model.statut;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import com.jeu.model.combat.Combat;
import com.jeu.model.combattant.Combattant;
import com.jeu.model.combattant.Stats;
import com.jeu.model.competence.Competence;

public class StatutTest {
    
    @Test
    void lireRenvoieLaValeurDeBaseDeChaqueStat() {
        Stats s = new Stats(20, 12, 3, 4, 5, 6, 7, 10);
        assertEquals(12, s.lire(TypeStatut.ATK));
        assertEquals(3, s.lire(TypeStatut.DEF));
        assertEquals(6, s.lire(TypeStatut.SPD));
        assertEquals(4, s.lire(TypeStatut.WILL));
        assertEquals(5, s.lire(TypeStatut.INT));
        assertEquals(7, s.lire(TypeStatut.AGI));
    }

    
}
