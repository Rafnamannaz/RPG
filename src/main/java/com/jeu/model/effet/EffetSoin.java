package com.jeu.model.effet;

import com.jeu.model.combattant.Combattant;
import com.jeu.model.statut.TypeStatut;

public class EffetSoin implements Effet{
    private final int valeur;
    private final int scallingInt;

    public EffetSoin(int valeur, int scallingInt){
        this.valeur = valeur;
        this.scallingInt = scallingInt;
    }

    @Override
    public void appliquer(Combattant lanceur, Combattant cible, String sourceId) {
        int bonus = lanceur.getStatEffective(TypeStatut.INT) * scallingInt / 100;
        cible.getStats().soigner(valeur + bonus);
    }
    
}
