package champollion;

import java.time.LocalDate;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
    Enseignant untel;
    UE uml, java;
    Salle salleA101;

    @BeforeEach
    public void setUp() {
        untel = new Enseignant("untel", "untel@gmail.com");
        uml = new UE("UML", 10, 20, 10);
        java = new UE("Programmation en java", 15, 15, 15);
        salleA101 = new Salle("A101", 35);
    }

    @Test
    public void testNouvelEnseignantSansService() {
        assertEquals(0, untel.heuresPrevues(),
            "Un nouvel enseignant doit avoir 0 heures prévues");
        assertEquals(0, untel.heuresPrevuesPourUE(uml),
            "Une UE non ajoutée doit valoir 0 heure prévue");
        assertTrue(untel.enSousService(),
            "Un nouvel enseignant (0h < 192h) doit être en sous-service");
    }

    @Test
    public void testAjouteHeuresEtCumul() {
        // 10h TD pour UML
        untel.ajouteEnseignement(uml, 0, 10, 0);
        assertEquals(10, untel.heuresPrevuesPourUE(uml),
            "L'enseignant doit avoir 10 heures prévues pour l'UE 'UML'");

        // +20h TD pour UML -> cumul 30h
        untel.ajouteEnseignement(uml, 0, 20, 0);
        assertEquals(30, untel.heuresPrevuesPourUE(uml),
            "L'enseignant doit avoir 30 heures prévues pour l'UE 'UML'");
    }

    @Test
    public void testCoefficientsEtArrondi() {
        // 1h CM (1.5) + 1h TD (1.0) + 1h TP (0.75) = 3.25 -> arrondi à 3
        untel.ajouteEnseignement(uml, 1, 1, 1);
        assertEquals(3, untel.heuresPrevuesPourUE(uml));

        // +1h TP (0.75) -> 1.5 + 1.0 + 1.5 = 4.0 -> 4
        untel.ajouteEnseignement(uml, 0, 0, 1);
        assertEquals(4, untel.heuresPrevuesPourUE(uml));

        // Deuxième UE : 1h TP seul = 0.75 -> arrondi à 1 ; total global = 4 + 1 = 5
        untel.ajouteEnseignement(java, 0, 0, 1);
        assertEquals(1, untel.heuresPrevuesPourUE(java));
        assertEquals(5, untel.heuresPrevues());
    }

    @Test
    public void testAjouteInterventionEtResteAPlanifier() {
        untel.ajouteEnseignement(uml, 10, 20, 10);
        assertEquals(20, untel.resteAPlanifier(uml, TypeIntervention.TD));

        // Intervention normale de 8h de TD en salle A101
        Intervention i1 = new Intervention(
            LocalDate.of(2026, 10, 10),
            8,
            false,
            8,
            salleA101,
            uml,
            untel,
            TypeIntervention.TD
        );
        untel.ajouteIntervention(i1);
        assertEquals(12, untel.resteAPlanifier(uml, TypeIntervention.TD));

        // Une intervention annulée ne doit pas déduire d'heures sur le reste à planifier
        Intervention iAnnulee = new Intervention(
            LocalDate.of(2026, 10, 12),
            12,
            true,
            10,
            salleA101,
            uml,
            untel,
            TypeIntervention.TD
        );
        untel.ajouteIntervention(iAnnulee);
        assertEquals(12, untel.resteAPlanifier(uml, TypeIntervention.TD));

        // Les autres types d'intervention (CM, TP) gardent leur volume prévu intact
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.TP));
    }

    @Test
    public void testDepassementServicePrevuLeveException() {
        untel.ajouteEnseignement(uml, 0, 10, 0);

        Intervention tropLongue = new Intervention(
            LocalDate.of(2026, 10, 15),
            11,
            false,
            8,
            salleA101,
            uml,
            untel,
            TypeIntervention.TD
        );

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(tropLongue));
    }

    @Test
    public void testEnSousService() {
        // 100h CM (150 eq TD) + 41h TD = 191 eq TD (< 192 -> en sous-service)
        untel.ajouteEnseignement(uml, 100, 41, 0);
        assertTrue(untel.enSousService());

        // +1h TD = 192 eq TD (seuil atteint -> plus en sous-service)
        untel.ajouteEnseignement(uml, 0, 1, 0);
        assertFalse(untel.enSousService());
    }
}
