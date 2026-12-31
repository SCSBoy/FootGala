package tournoi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import tournoi.exception.EquipeEnDoubleException;
import tournoi.exception.NomInvalideException;
import tournoi.exception.NumeroInvalideException;
import tournoi.modele.Equipe;
import tournoi.modele.Joueur;
import tournoi.modele.Tournoi;

class EquipeTest {
    @Test
    void refuseDeuxEquipesDeMemeNomSansTenirCompteDesMajuscules() throws Exception {
        Tournoi t = new Tournoi(1, "Test");
        t.ajouterEquipe(new Equipe("Cap Nord FC"));
        assertThrows(EquipeEnDoubleException.class, () -> t.ajouterEquipe(new Equipe("cap nord fc")));
        assertEquals(1, t.getEquipes().size());
    }

    @Test
    void refuseUnNomVide() throws Exception {
        Tournoi t = new Tournoi(1, "Test");
        Equipe e = new Equipe("Phare United");
        t.ajouterEquipe(e);
        assertThrows(NomInvalideException.class, () -> t.renommerEquipe(e, "   "));
        assertEquals("Phare United", e.getNom());
    }

    @Test
    void uneEquipePeutGarderSonPropreNom() throws Exception {
        Tournoi t = new Tournoi(1, "Test");
        Equipe e = new Equipe("Phare United");
        t.ajouterEquipe(e);
        t.renommerEquipe(e, "PHARE United");
        assertEquals("PHARE United", e.getNom());
    }

    @Test
    void refuseUnNumeroDejaPrisOuHorsLimites() throws Exception {
        Equipe e = new Equipe("Phare United");
        e.ajouterJoueur(new Joueur("A", "Milieu", 10));
        assertThrows(NumeroInvalideException.class, () -> e.ajouterJoueur(new Joueur("B", "Milieu", 10)));
        assertThrows(NumeroInvalideException.class, () -> e.ajouterJoueur(new Joueur("C", "Milieu", 100)));
        assertEquals(1, e.getJoueurs().size());
    }

    @Test
    void compareLesPointsPuisLaDifferencePuisLesButs() {
        Equipe premiere = new Equipe("Première");
        Equipe seconde = new Equipe("Seconde");
        premiere.ajouterPoints(4);
        seconde.ajouterPoints(4);
        premiere.ajouterMatch(3, 1);
        seconde.ajouterMatch(2, 0);
        assertTrue(premiere.compareTo(seconde) < 0, "même différence, plus de buts marqués");
        seconde.ajouterPoints(1);
        assertTrue(premiere.compareTo(seconde) > 0, "moins de points");
    }
}
