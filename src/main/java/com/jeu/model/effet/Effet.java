package com.jeu.model.effet;

import com.jeu.model.combattant.Combattant;

public interface Effet {
    void appliquer(Combattant lanceur, Combattant cible, String sourceId);
}
