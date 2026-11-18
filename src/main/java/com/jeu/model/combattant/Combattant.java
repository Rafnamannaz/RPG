package com.jeu.model.combattant;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.jeu.model.competence.Competence;
import com.jeu.model.statut.Statut;
import com.jeu.model.statut.TypeStatut;


public abstract class Combattant {
    private final String nom;
    private final Stats stats;
    private final List<Competence> competences;
    private final List<Statut> statuts = new ArrayList<>();

    public Combattant(String nom, Stats stats, List<Competence> competences) {
        this.nom = nom;
        this.stats = stats;
        this.competences = competences;
    }

    public String getNom() {
        return nom;
    }
    public Stats getStats() {
        return stats;
    }
    public List<Competence> getCompetences() {
        return competences;
    }

    public void appliquerStatut(Statut nouveau) {
        for (Statut actif : statuts) {
            if (actif.memeIdentite(nouveau)) {
                actif.rafraichir();
                return;
            }
        }
        statuts.add(nouveau);
    }

    public void finDeTour() {
        Iterator<Statut> iterator = statuts.iterator();
        while (iterator.hasNext()) {
            Statut statut = iterator.next();
            statut.decrementerDuree();
            if (statut.estExpire()) {
                iterator.remove();
            }
        }
    }
    
    public int getStatEffective(TypeStatut type) {
        int valeur = stats.lire(type);
        for (Statut s : statuts) {
            if (s.getType() == type) {
                valeur += s.getValeur();
            }
        }
        return Stats.plafond(valeur);
    }

    public int getAtkEffective() {
        return getStatEffective(TypeStatut.ATK);
    }
    public int getDefEffective() {
        return getStatEffective(TypeStatut.DEF);
    }
    public int getSpdEffective() {
        return getStatEffective(TypeStatut.SPD);
    }
    public int getWillEffective() {
        return getStatEffective(TypeStatut.WILL);
    }
    public int getIntelEffective() {
        return getStatEffective(TypeStatut.INT);
    }
    public int getAgiEffective() {
        return getStatEffective(TypeStatut.AGI);
    }


}
