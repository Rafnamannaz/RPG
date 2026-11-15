package com.jeu.model.combattant;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import com.jeu.model.statut.TypeDegats;

class StatsTest {

    @Test
    void soignerNeDepassePasPvMax() {
        Stats s = new Stats(20, 5, 3, 3, 5, 5, 5, 0);
        s.recevoirDegats(5, TypeDegats.BRUTE);
        s.soigner(10);
        assertEquals(20, s.getPvActuel());
    }
}