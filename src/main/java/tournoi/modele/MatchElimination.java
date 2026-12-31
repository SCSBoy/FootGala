package tournoi.modele;
import tournoi.exception.PhaseInvalideException;
import tournoi.exception.ScoreNegatifException;
import tournoi.exception.TournoiException;
import tournoi.exception.VainqueurManquantException;
/** Un match à élimination directe : en cas de nul, les tirs au but désignent
le vainqueur. */
public class MatchElimination extends Match {
 private static final long serialVersionUID = 1L;
 private final String tour;
 private TirAuBut seance;
 public MatchElimination(int numero, String tour, Equipe equipeA, Equipe
equipeB) {
 super(numero, equipeA, equipeB);
 this.tour = tour;
 }
 /** Rien à faire : un match à élimination ne change pas le classement des
poules. */
 @Override
 protected void appliquerResultat() {
 }
 @Override
 public Equipe getVainqueur() {
 if (!estJoue) return null;
 if (scoreA != scoreB) return scoreA > scoreB ? equipeA : equipeB;
 if (seance == null) return null; // nul : la séance reste à saisir
 return seance.estEquipeAVainqueur() ? equipeA : equipeB;
 }
 public void setSeanceTirAuBut(int tirsA, int tirsB) throws
TournoiException {
 if (!attendTirsAuBut()) {
 throw new PhaseInvalideException("Les tirs au but ne se
saisissent qu'une fois, après un match nul.");
 }
 if (tirsA < 0 || tirsB < 0) throw new ScoreNegatifException();
 if (tirsA == tirsB) throw new VainqueurManquantException(numero);
 seance = new TirAuBut(tirsA, tirsB);
 }
 /** Vrai si le match est nul et que la séance n'est pas encore saisie. */
 public boolean attendTirsAuBut() {
 return estJoue && scoreA == scoreB && seance == null;
 }
 public String getTour() {
 return tour;
 }
 /** La séance de tirs au but, ou null s'il n'y en a pas eu. */
 public TirAuBut getSeance() {
 return seance;
 }
}