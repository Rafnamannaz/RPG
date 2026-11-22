package com.jeu.model.effet;

import java.util.HashMap;
import java.util.Map;

import com.jeu.model.statut.TypeDegats;
import com.jeu.model.statut.TypeStatut;

public class EffetRegistre {

    @FunctionalInterface 
    public interface Fabrique {
        Effet creer(Map<String, Object> params);
    }

    private final Map<String, Fabrique> fabriques = new HashMap<>();

    public EffetRegistre(){
        enregister("SOIN", p -> new EffetSoin(
            entier(p, "valeur"),
            entier(p, "pourcentageInt")));

        enregister("DEGAT", p -> new EffetDegat(
            entier(p, "valeur"),
            enumValeur(TypeDegats.class, p, "typeDegats"),
            enumValeur(TypeStatut.class, p, "statScaling"),
            entier(p, "pourcentageScaling")));

        enregister("STATUT", p -> new EffetStatut(
            enumValeur(TypeStatut.class, p, "type"),
            entier(p, "valeur"),
            entier(p, "duree")));


    }

    public void enregister(String type, Fabrique fabrique){
        fabriques.put(type, fabrique);
    }

    public Effet creer(String type, Map<String, Object> params){
        Fabrique fabrique = fabriques.get(type);
        if(fabrique == null){
            throw new IllegalArgumentException("Type d'effet inconnu : " + type);
        }
        try {
            return fabrique.creer(params);
        } catch (RuntimeException e){
            throw new IllegalArgumentException("Effet " + type + " invalide : " + e.getMessage(), e);
        }
    }


    static int entier(Map<String, Object> p, String cle){
        if(!(p.get(cle) instanceof Integer valeur)){
            throw new IllegalArgumentException("paramètre " + cle + " absent ou non entier");
        }
        return valeur;
    }

    static <E extends  Enum<E>> E enumValeur(Class<E> classe, Map<String, Object> p, String cle){
        if (!(p.get(cle) instanceof String nom)){
            throw new IllegalArgumentException("paramètre " + cle + " absent ou non textuel");
        }
        try{
            return Enum.valueOf(classe, nom);
        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException("paramètre " + cle + " : valeur inconnue " + nom + " " + e);
        }
    }
}
