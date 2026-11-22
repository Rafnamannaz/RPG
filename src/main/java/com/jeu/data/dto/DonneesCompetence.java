package com.jeu.data.dto;

import java.util.List;


public record DonneesCompetence(
    String id,
    String nom,
    int cout,
    String cible,
    List<DonneesEffet> effets) {}
