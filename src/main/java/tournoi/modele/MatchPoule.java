package tournoi.modele;
/** Un match de la phase de poules : il rapporte des points et peut finir sur un nul. */
public class MatchPoule extends Match {
    private static final long serialVersionUID = 1L;
    public static final int POINTS_VICTOIRE = 3;
    public static final int POINTS_NUL = 1;
    private final int journee;
    public MatchPoule(int numero, int journee, Equipe equipeA, Equipe equipeB) {
        super(numero, equipeA, equipeB);
        this.journee = journee;
    }
 @Override
 protected void appliquerResultat() {
    equipeA.ajouterMatch(scoreA, scoreB);
    equipeB.ajouterMatch(scoreB, scoreA);
    if (scoreA == scoreB) {
        equipeA.ajouterPoints(POINTS_NUL);
        equipeB.ajouterPoints(POINTS_NUL);
        } else {
            getVainqueur().ajouterPoints(POINTS_VICTOIRE);
        }
    }
    @Override
    public Equipe getVainqueur() {
        if (!estJoue || scoreA == scoreB) return null;
        return scoreA > scoreB ? equipeA : equipeB;
    }
    public int getJournee() {
        return journee;
    }
}