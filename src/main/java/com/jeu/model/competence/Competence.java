package com.jeu.model.competence;

import com.jeu.model.effet.Effet;
import java.util.List;

public class Competence {
    private final String nom;
    private final String id;
    private final int cout;
    private final TypeCible cible;
    private final List<Effet> effet; 
    
    public Competence(String nom, String Id, int cout, TypeCible cible, List<Effet> effet) {
        this.nom = nom;
        this.id = Id;
        if (cout < 0) {
            throw new IllegalArgumentException("Le coût d'une compétence ne peut pas être négatif.");
        }
        this.cout = cout;
        this.cible = cible;
        this.effet = List.copyOf(effet);
    }
    
    //#region Getters and setters
    public String getNom() {
        return nom;
    }
    
    public String getId() {
        return id;
    }
    
    public int getCout() {
        return cout;
    }
    public TypeCible getCible() {
        return cible;
    }
    public List<Effet> getEffet() {
        return effet;
    }
    //#endregion
}
