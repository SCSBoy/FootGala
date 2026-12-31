package tournoi.modele;
import java.io.Serializable;
/** Le résultat d'une séance de tirs au but. MatchElimination garantit que
les totaux sont différents. */
public class TirAuBut implements Serializable {
 private static final long serialVersionUID = 1L;
 private final int tirsEquipeA;
 private final int tirsEquipeB;
 public TirAuBut(int tirsEquipeA, int tirsEquipeB) {
 this.tirsEquipeA = tirsEquipeA;
 this.tirsEquipeB = tirsEquipeB;
 }
 public boolean estEquipeAVainqueur() {
 return tirsEquipeA > tirsEquipeB;
 }
 public int getTirsEquipeA() {
 return tirsEquipeA;
 }
 public int getTirsEquipeB() {
 return tirsEquipeB;
 }
}