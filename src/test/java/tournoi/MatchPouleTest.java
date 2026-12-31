package tournoi;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tournoi.exception.ButeursIncoherentsException;
import tournoi.exception.MatchDejaJoueException;
import tournoi.exception.MinuteInvalideException;
import tournoi.exception.ScoreNegatifException; 

import tournoi.modele.But;
import tournoi.modele.Equipe;
import tournoi.modele.MatchPoule;

class MatchPouleTest {
    private Equipe a;
    private Equipe b;
    private MatchPoule match;
    @BeforeEach
    void preparer() {
        a = Aide.equipe("A");
        b = Aide.equipe("B");
        match = new MatchPoule(1, 1, a, b);
    }
    @Test
    void uneVictoireRapporteTroisPoints() throws Exception {
        Aide.jouer(match, 2, 1);
        assertSame(a, match.getVainqueur());
        assertSame(b, match.getPerdant());
        assertEquals(3, a.getPoints());
        assertEquals(0, b.getPoints());
        assertEquals(-1, b.getDifference());
    } 

    @Test
    void unNulRapporteUnPointChacun() throws Exception {
        Aide.jouer(match, 1, 1);
        assertNull(match.getVainqueur());
        assertEquals(1, a.getPoints());
        assertEquals(1, b.getPoints());
    }
    @Test
    void refuseUnScoreNegatifSansRienModifier() {
        assertThrows(ScoreNegatifException.class, () ->
        match.enregistrerScore(-1, 0, List.of()));
        assertFalse(match.estJoue());
        assertEquals(0, b.getPoints());
    } 

    @Test
    void refuseDeRejouerUnMatch() throws Exception {
        Aide.jouer(match, 1, 0);
        assertThrows(MatchDejaJoueException.class, () -> Aide.jouer(match, 0,
        3));
        assertEquals(3, a.getPoints());
        assertEquals(1, match.getScoreA());
    }
    @Test
    void refuseUnScoreSansSesButeurs() {
        assertThrows(ButeursIncoherentsException.class, () ->
match.enregistrerScore(2, 0, Aide.buts(match, 1, 1)));
    }
    @Test
    void refuseUneMinuteImpossible() {
        assertThrows(MinuteInvalideException.class, () -> new
But(a.getJoueurs().get(0), a, 0, false));
        assertThrows(MinuteInvalideException.class, () -> new
But(a.getJoueurs().get(0), a, 121, false));
    }
}

