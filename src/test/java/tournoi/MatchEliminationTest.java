package tournoi;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tournoi.exception.PhaseInvalideException;
import tournoi.exception.VainqueurManquantException;
import tournoi.modele.Equipe;
import tournoi.modele.MatchElimination;
class MatchEliminationTest {
 private Equipe a;
 private Equipe b;
 private MatchElimination m;
 @BeforeEach
 void preparer() {
 a = Aide.equipe("A");
 b = Aide.equipe("B");
 m = new MatchElimination(25, "Demi-finale", a, b);
 }
 @Test
 void unNulSeDecideAuxTirsAuBut() throws Exception {
 Aide.jouer(m, 1, 1);
 assertNull(m.getVainqueur());
 assertTrue(m.attendTirsAuBut());
 assertThrows(VainqueurManquantException.class, () ->
m.setSeanceTirAuBut(3, 3));
 m.setSeanceTirAuBut(3, 4);
 assertSame(b, m.getVainqueur());
 assertThrows(PhaseInvalideException.class, () ->
m.setSeanceTirAuBut(5, 4), "une seule séance");
 }
 @Test
 void pasDeTirsAuButSansMatchNul() throws Exception {
 assertThrows(PhaseInvalideException.class, () ->
m.setSeanceTirAuBut(4, 3));
 Aide.jouer(m, 2, 1);
 assertThrows(PhaseInvalideException.class, () ->
m.setSeanceTirAuBut(4, 3));
 }
 @Test
 void lesMatchsAEliminationNeChangentPasLesPointsDesPoules() throws
Exception {
 Aide.jouer(m, 2, 0);
 assertEquals(0, a.getPoints());
 assertEquals(0, a.getButsMarques());
 }
}