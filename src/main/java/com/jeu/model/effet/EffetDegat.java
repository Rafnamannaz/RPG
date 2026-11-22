package com.jeu.model.effet;

import com.jeu.model.combattant.Combattant;
import com.jeu.model.statut.TypeDegats;
import com.jeu.model.statut.TypeStatut;

public class EffetDegat implements Effet {
    private final int valeur;
    private final TypeDegats typeDegats;   
    private final TypeStatut statScaling; 
    private final int pourcentageScaling;  

    public EffetDegat(int valeur, TypeDegats typeDegats, TypeStatut statScaling, int pourcentageScaling) {
        this.valeur = valeur;
        this.typeDegats = typeDegats;
        this.statScaling = statScaling;
        this.pourcentageScaling = pourcentageScaling;
    }

    @Override
    public void appliquer(Combattant lanceur, Combattant cible, String sourceId) {
        int bonus = lanceur.getStatEffective(statScaling) * pourcentageScaling / 100;
        cible.getStats().recevoirDegats(valeur + bonus, typeDegats);
    }
}