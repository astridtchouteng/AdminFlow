package be.adminflow.dossier.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatutDossierTest {

    @ParameterizedTest(name = "{0} -> {1} : {2}")
    @CsvSource({
            // source, cible, attendu
            "OUVERT, OUVERT, false",
            "OUVERT, SOUMIS, true",
            "OUVERT, VALIDE, false",
            "OUVERT, REJETE, false",

            "SOUMIS, OUVERT, true",
            "SOUMIS, SOUMIS, false",
            "SOUMIS, VALIDE, true",
            "SOUMIS, REJETE, true",

            "VALIDE, OUVERT, false",
            "VALIDE, SOUMIS, false",
            "VALIDE, VALIDE, false",
            "VALIDE, REJETE, false",

            "REJETE, OUVERT, false",
            "REJETE, SOUMIS, false",
            "REJETE, VALIDE, false",
            "REJETE, REJETE, false"
    })
    void peutPasserA(StatutDossier source, StatutDossier cible, boolean attendu) {
        assertEquals(attendu, source.peutPasserA(cible));
    }
}
