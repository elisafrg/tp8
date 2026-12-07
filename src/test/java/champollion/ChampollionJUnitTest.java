package champollion;

import java.time.LocalDate;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
    Enseignant untel;
    UE uml, java;

    @BeforeEach
    public void setUp() {
        untel = new Enseignant("untel", "untel@gmail.com");
        uml = new UE("UML");
        java = new UE("Programmation en java");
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
    public void testAjouteHeures() {
        // 10h TD pour UML
        untel.ajouteEnseignement(uml, 0, 10, 0);
        assertEquals(10, untel.heuresPrevuesPourUE(uml),
            "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

        // 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);
        assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
            "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");
    }

    @Test
    public void testCoefficientsEtArrondi() {
        // 1h CM (1.5) + 1h TD (1.0) + 1h TP (0.75) = 3.25 -> arrondi à 3
        untel.ajouteEnseignement(uml, 1, 1, 1);
        assertEquals(3, untel.heuresPrevuesPourUE(uml));

        // Ajout de 1h TP supplémentaire -> 1.5 + 1.0 + 1.5 = 4.0 -> 4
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

        Intervention i1 = new Intervention(LocalDate.now(), 8, false, 8, uml, TypeIntervention.TD);
        untel.ajouteIntervention(i1);
        assertEquals(12, untel.resteAPlanifier(uml, TypeIntervention.TD));

        // Une intervention annulée ne déduit pas d'heures sur le reste à planifier
        Intervention iAnnulee = new Intervention(LocalDate.now(), 12, true, 10, uml, TypeIntervention.TD);
        untel.ajouteIntervention(iAnnulee);
        assertEquals(12, untel.resteAPlanifier(uml, TypeIntervention.TD));
    }

    @Test
    public void testDepassementServicePrevuLeveException() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        Intervention tropLongue = new Intervention(LocalDate.now(), 11, false, 8, uml, TypeIntervention.TD);

        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(tropLongue));
    }

    @Test
    public void testEnSousService() {
        // 100h CM (150 eq TD) + 41h TD = 191 eq TD (< 192 -> sous-service)
        untel.ajouteEnseignement(uml, 100, 41, 0);
        assertTrue(untel.enSousService());

        // +1h TD = 192 eq TD (plus en sous-service)
        untel.ajouteEnseignement(uml, 0, 1, 0);
        assertFalse(untel.enSousService());
    }
}
