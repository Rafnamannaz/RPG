package com.jeu.model.effet;

import com.jeu.model.combattant.Combattant;
import com.jeu.model.statut.Statut;
import com.jeu.model.statut.TypeStatut;

public class EffetStatut implements Effet {
    private final TypeStatut type;
    private final int valeur;
    private final int duree;

    public EffetStatut(TypeStatut type, int valeur, int duree) {
        this.type = type;
        this.valeur = valeur;
        this.duree = duree;
    }

    @Override
    public void appliquer(Combattant lanceur, Combattant cible, String sourceId) {
        cible.appliquerStatut(new Statut(sourceId, type, valeur, duree));
    }
}