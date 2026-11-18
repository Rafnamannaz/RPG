package com.jeu.model.statut;

public class Statut {
    private final String source;
    private final TypeStatut type;
    private final int valeur;
    private final int dureeInitiale;
    private int duree;

    public Statut(String source, TypeStatut type, int valeur, int duree) {
        this.source = source;
        this.type = type;
        this.valeur = valeur;
        this.dureeInitiale = duree;
        this.duree = duree;
    }

    //#region Getters and setters
    public int getDuree() {
        return duree;
    }
    public TypeStatut getType() {
        return type;
    }
    public int getValeur() {
        return valeur;
    }
    public String getSource() {
        return source;
    }

    //endregion

    public boolean memeIdentite(Statut autre) {
        return source.equals(autre.source) && type == autre.type;
    }

    public boolean estExpire() {
        return duree <= 0;
    }
    public void rafraichir() {
        this.duree = dureeInitiale;
    }

    public void decrementerDuree() {
        if (duree > 0) {
            duree--;
        }
    }
}
