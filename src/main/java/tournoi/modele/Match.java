package tournoi.modele;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import tournoi.exception.ButeursIncoherentsException;
import tournoi.exception.MatchDejaJoueException;
import tournoi.exception.ScoreNegatifException;
import tournoi.exception.TournoiException; 

/**
 * Ce que tous les matchs ont en commun.
 * L'enregistrement du score est écrit une seule fois ici. Chaque sous-classe
décide
 * de l'effet du résultat (appliquerResultat) et de la façon de désigner le
vainqueur.
 */
public abstract class Match implements Serializable {
    private static final long serialVersionUID = 1L;
    protected final int numero;
    protected final Equipe equipeA;
    protected final Equipe equipeB;
    protected int scoreA;
    protected int scoreB;
    protected boolean estJoue;
    private List<But> buts = new ArrayList<>();
    protected Match(int numero, Equipe equipeA, Equipe equipeB) {
        this.numero = numero;
        this.equipeA = equipeA;
        this.equipeB = equipeB;
    }

/**
 * Enregistre le score et les buteurs.
 * Toutes les vérifications passent avant la première modification :
 * une saisie refusée ne laisse aucune trace.
 */
    public final void enregistrerScore(int scoreA, int scoreB, List<But>buts) throws TournoiException {
        if (estJoue) throw new MatchDejaJoueException(numero);
        if (scoreA < 0 || scoreB < 0) throw new ScoreNegatifException();
        long butsA = buts.stream().filter(b -> b.getBeneficiaire() ==
        equipeA).count();
        long butsB = buts.stream().filter(b -> b.getBeneficiaire() ==
        equipeB).count();
        if (butsA != scoreA || butsB != scoreB || butsA + butsB !=
        buts.size()) {
            throw new ButeursIncoherentsException();
        }
        this.scoreA = scoreA;
        this.scoreB = scoreB;
        this.buts = new ArrayList<>(buts);
        this.buts.sort(Comparator.comparingInt(But::getMinute));
        this.estJoue = true;
        appliquerResultat();
    }
    /** Appelée une seule fois, juste après l'enregistrement du score. */
    protected abstract void appliquerResultat();
    /** Le vainqueur, ou null si le match n'est pas joué ou n'a pas de
    vainqueur. */
    public abstract Equipe getVainqueur();
    /** Le perdant, ou null s'il n'y a pas de vainqueur. */
    public Equipe getPerdant() {
    Equipe vainqueur = getVainqueur();
    if (vainqueur == null) return null;
        return vainqueur == equipeA ? equipeB : equipeA;
    }
    public boolean concerne(Equipe equipe) {
        return equipeA == equipe || equipeB == equipe;
    } 

    public int getNumero() {
        return numero;
    }
    public Equipe getEquipeA() {
        return equipeA;
    }
    public Equipe getEquipeB() {
        return equipeB;
    }
    public int getScoreA() {
        return scoreA;
    }
    public int getScoreB() {
        return scoreB;
    } 
    public boolean estJoue() {
        return estJoue;
    }
    public List<But> getButs() {
        return Collections.unmodifiableList(buts);
    }
}
