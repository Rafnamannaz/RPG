package com.jeu.model.combattant;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import com.jeu.model.statut.TypeDegats;
import com.jeu.model.statut.TypeStatut;

class StatsTest {

    @Test
    void soignerNeDepassePasPvMax() {
        Stats s = new Stats(20, 5, 3, 3, 5, 5, 5, 0);
        s.recevoirDegats(5, TypeDegats.BRUTE);
        s.soigner(10);
        assertEquals(20, s.getPvActuel());
    }

    @Test
    void manaNeDepassePasManaMax() {
        Stats s = new Stats(20, 5, 3, 3, 5, 5, 5, 5);
        s.depenserMana(3); // Dépenser 3 points de mana donc 2 actuellement
        s.regenererMana(); // Régénérer 5 points de mana donc 7 actuellement mais le maximum est 5
        assertEquals(5, s.getManaActuel());
    }

    @Test
    void recevoirDegatsNeDescendPasEnDessousDeZero() {
        Stats s = new Stats(20, 5, 3, 3, 5, 5, 5, 0);
        s.recevoirDegats(25, TypeDegats.BRUTE);
        assertEquals(0, s.getPvActuel());
    }

    @Test
    void recevoirDegatsReduitCorrectementLesDegatsPhysiques() {
        Stats s = new Stats(100, 5, 10, 50, 5, 5, 5, 0);
        s.recevoirDegats(100, TypeDegats.PHYSIQUE);
        assertEquals(10, s.getPvActuel()); // 100 * 100/110 = 90~~ , ont tronque les entiers donc 90
    }

    @Test
    void recevoirDegatsReduitCorrectementLesDegatsMagiques() {
        Stats s = new Stats(100, 5, 10, 50, 5, 5, 5, 0);
        s.recevoirDegats(100, TypeDegats.MAGIQUE);
        assertEquals(34, s.getPvActuel()); // 100 * 100/150 = 66~~ , ont tronque les entiers donc 66
    }

    @Test
    void recevoirDegatsNeReduitPasLesDegatsBruts() {
        Stats s = new Stats(20, 5, 3, 3, 5, 5, 5, 0);
        s.recevoirDegats(10, TypeDegats.BRUTE);
        assertEquals(10, s.getPvActuel());
    }

    @Test
    void statNegativeEstPlafonneeA0() {
        Stats s = new Stats(20, 5, -4, 3, 5, 5, 5, 0);
        assertEquals(0, s.getDef());
    }

    @Test
    void degatsNegatifsNeSoignentPas() {
        Stats s = new Stats(20, 5, 3, 3, 5, 5, 5, 0);
        int subis = s.recevoirDegats(-10, TypeDegats.BRUTE);
        assertEquals(20, s.getPvActuel());
        assertEquals(0, subis);
    }

    @Test
    void valeurRetourneeEstLesDegatsReellementSubis() {
        Stats s = new Stats(20, 5, 3, 3, 5, 5, 5, 0);
        s.recevoirDegats(17, TypeDegats.BRUTE); // il reste 3 PV
        int subis = s.recevoirDegats(10, TypeDegats.BRUTE);
        assertEquals(3, subis); // 10 calculés, mais 3 réellement perdus
        assertEquals(0, s.getPvActuel());
    }

    @Test 
    void DefenseNegativeNeCassePasLeCalculDeDegats() {
        Stats s = new Stats(20, 5, -10, 3, 5, 5, 5, 0);
        int subis = s.recevoirDegats(10, TypeDegats.PHYSIQUE);
        assertEquals(10, subis);
    }

    @Test
    void lireRenvoieLaValeurDeBaseDeChaqueStat() {
        Stats s = new Stats(20, 12, 3, 4, 5, 6, 7, 10);
        assertEquals(12, s.lire(TypeStatut.ATK));
        assertEquals(3, s.lire(TypeStatut.DEF));
        assertEquals(6, s.lire(TypeStatut.VIT));
        assertEquals(4, s.lire(TypeStatut.WILL));
        assertEquals(5, s.lire(TypeStatut.INT));
        assertEquals(7, s.lire(TypeStatut.AGI));
    }

    
}