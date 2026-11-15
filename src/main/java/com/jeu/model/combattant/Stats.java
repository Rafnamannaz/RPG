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
        this.pvActuel = plafond(pvMax);
        this.manaMax = manaMax;
        this.manaActuel = plafond(manaMax);
        this.atk = plafond(atk);
        this.def = plafond(def);
        this.will = plafond(will);
        this.intel = plafond(intel);
        this.spd = plafond(spd);
        this.agi = plafond(agi);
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
    
    // aucune stats ne peut descendre en dessous de 0
    static int plafond(int valeur){
        return Math.max(valeur, 0);
    }

    private int reduireDegats(int degats, int res) {
        return degats * 100 / (100 + res);
    }
    public int recevoirDegats(int degats, TypeDegats type) {
        int pvAvant = pvActuel;
        int degatsBrut = plafond(degats);

        int degatsSubis = switch(type) {
            case MAGIQUE -> reduireDegats(degatsBrut, will);
            case PHYSIQUE -> reduireDegats(degatsBrut, def);
            case BRUTE -> degatsBrut; // Pas de réduction pour les dégâts bruts
        };

        pvActuel = Math.max(pvAvant - degatsSubis, 0);
        return pvAvant - pvActuel; // Retourne les dégâts réellement subis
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
