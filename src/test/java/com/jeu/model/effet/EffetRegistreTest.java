package com.jeu.model.effet;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.Test;

public class EffetRegistreTest {
    @Test
    void paramètreManquantNommeLEffetEtLaCle() {
        EffetRegistre registre = new EffetRegistre();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> registre.creer("SOIN", Map.of("valeur", 5)));
        assertTrue(e.getMessage().contains("SOIN"));
        assertTrue(e.getMessage().contains("pourcentageInt"));
    }
}
