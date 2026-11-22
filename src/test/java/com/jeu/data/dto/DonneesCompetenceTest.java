package com.jeu.data.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.InputStream;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


class DonneesCompetenceTest {

    @Test
    void lisLesCompetencesDuFichierDeTest() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream in = getClass().getResourceAsStream("/data/competences_test.json")) {
            assertEquals(false, in == null, "fichier de test introuvable");
            var racine = mapper.readValue(in, new TypeReference<java.util.Map<String, List<DonneesCompetence>>>() {});
            List<DonneesCompetence> competences = racine.get("competences");

            assertEquals(2, competences.size());

            DonneesCompetence soin = competences.get(0);
            assertEquals("soin_leger", soin.id());
            assertEquals(10, soin.cout());
            assertEquals("SOIN", soin.effets().get(0).type());
            assertEquals(5, soin.effets().get(0).params().get("valeur"));
            assertInstanceOf(Integer.class, soin.effets().get(0).params().get("valeur"));

            DonneesCompetence berserk = competences.get(1);
            assertEquals("ATK", berserk.effets().get(0).params().get("type"));
        }
    }
}