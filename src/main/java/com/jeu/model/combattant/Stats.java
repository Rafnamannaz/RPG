package com.jeu.model.combattant;

import com.jeu.model.statut.TypeDegats;
import com.jeu.model.statut.TypeStatut;

public class Stats {
    
    private final int pvMax; // Points de vie maximum
    private final int manaMax; // Points de mana maximum
    private final int atk; // Attaque, pour les dégâts physiques
    private final int def; // Défense, pour réduire les dégâts physiques
    private final int will; // Volonté, pour réduire les dégâts magiques
    private final int intel; // Intelligence, pour les sorts
    private final int spd; // Vitesse, pour définir l'ordre des tours
    private final int agi; // Agilité, pour esquiver

    private int manaActuel; // Points de mana actuels
    private int pvActuel; // Points de vie actuels

    public Stats(int pvMax, int atk, int def, int will, int intel, int spd, int agi, int manaMax) {
        this.pvMax = plafond(pvMax);
        this.pvActuel = plafond(pvMax);
        this.manaMax = plafond(manaMax);
        this.manaActuel = plafond(manaMax);
        this.atk = plafond(atk);
        this.def = plafond(def);
        this.will = plafond(will);
        this.intel = plafond(intel);
        this.spd = plafond(spd);
        this.agi = plafond(agi);
    }

    //#region Getters and Setters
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
        pvActuel = Math.min(pvActuel + plafond(soins), pvMax);
    }

    public boolean depenserMana(int cout) {
        if (cout < 0 || manaActuel < cout) {
            return false;
        }
        manaActuel -= cout;
        return true;
    }

    public void regenererMana() {
        manaActuel = Math.min(manaActuel + intel, manaMax); // Régénération de 1 point de mana par tour
    }
    public boolean estVivant() {
        return pvActuel > 0;
    }

    public int lire(TypeStatut type) {
    return switch (type) {
        case ATK  -> atk;
        case DEF  -> def;
        case SPD  -> spd;
        case WILL -> will;
        case INT  -> intel;
        case AGI  -> agi;
    };
}

}
