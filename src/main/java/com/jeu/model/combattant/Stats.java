package com.jeu.model.combattant;

import com.jeu.model.statut.TypeDegats;

public class Stats {
    private int pvActuel; // Points de vie actuels
    private int pvMax; // Points de vie maximum
    private int manaActuel; // Points de mana actuels
    private int manaMax; // Points de mana maximum
    private int atk; // Attaque, pour les dégâts physiques
    private int def; // Défense, pour réduire les dégâts physiques
    private int will; // Volonté, pour réduire les dégâts magiques
    private int intel; // Intelligence, pour les sorts
    private int spd; // Vitesse, pour définir l'ordre des tours
    private int agi; // Agilité, pour esquiver

    public Stats(int pvMax, int atk, int def, int will, int intel, int spd, int agi, int manaMax) {
        this.pvMax = pvMax;
        this.pvActuel = pvMax;
        this.manaMax = manaMax;
        this.manaActuel = manaMax;
        this.atk = atk;
        this.def = def;
        this.will = will;
        this.intel = intel;
        this.spd = spd;
        this.agi = agi;
    }

    //#region Getters
    public int getPvActuel() {
        return pvActuel;
    }

    public int getPvMax() {
        return pvMax;
    }

    public int getManaActuel() {
        return manaActuel;
    }

    public int getManaMax() {
        return manaMax;
    }

    public int getAtk() {
        return atk;
    }

    public int getDef() {
        return def;
    }

    public int getWill() {
        return will;
    }

    public int getIntel() {
        return intel;
    }

    public int getSpd() {
        return spd;
    }

    public int getAgi() {
        return agi;
    }
    //#endregion
    
    public int recevoirDegats(int degats, TypeDegats type) {
        int degatsSubis = 0;
        if (type == TypeDegats.MAGIQUE) {
            degatsSubis = degats - will;
        } else if (type == TypeDegats.PHYSIQUE) {
            degatsSubis = degats - def;
        } else if (type == TypeDegats.BRUTE) {
            degatsSubis = degats - 0; // Pas de réduction pour les dégâts bruts
        }

        if (degatsSubis < 0) {
            degatsSubis = 0;
        }
        pvActuel -= degatsSubis;
        if (pvActuel < 0) {
            pvActuel = 0;
        }
        return degatsSubis;
    }

    public void soigner(int soins) {
        pvActuel += soins;
        if (pvActuel > pvMax) {
            pvActuel = pvMax;
        }
    }

    public boolean depenserMana(int cout) {
        if (manaActuel - cout < 0) {
            return false;
        }
        manaActuel -= cout;
        return true;
    }
    public void regenererMana() {
        manaActuel += intel;
        if (manaActuel > manaMax) {
            manaActuel = manaMax;
        }
    }
    public boolean estVivant() {
        return pvActuel > 0;
    }

}
