package tournoi.modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import tournoi.exception.NumeroInvalideException;

/**
 * Une équipe et ses joueurs.
 * Les points et les buts gardés ici sont ceux de la phase de poules : ils servent au classement.
 * Les statistiques de tout le tournoi sont calculées par le service Statistiques.
 */
public class Equipe implements Comparable<Equipe>, Serializable {

    private static final long serialVersionUID = 1L;

    public static final List<String> MOTIFS = List.of("bande", "moities", "chevron", "diagonale");

    private String nomEquipe;
    private String couleur1;
    private String couleur2;
    private String motif;
    private int rangTirage;
    private int points;
    private int matchsJoues;
    private int butsMarques;
    private int butsEncaisses;
    private final List<Joueur> joueurs = new ArrayList<>();

    public Equipe(String nomEquipe) {
        this(nomEquipe, "#C2272D", "#FFFFFF", "bande");
    }

    public Equipe(String nomEquipe, String couleur1, String couleur2, String motif) {
        this.nomEquipe = nomEquipe;
        this.couleur1 = couleur1;
        this.couleur2 = couleur2;
        this.motif = motif;
    }

    // ----- Joueurs -----

    public void ajouterJoueur(Joueur joueur) throws NumeroInvalideException {
        verifierNumero(joueur, joueur.getNumero());
        joueurs.add(joueur);
    }

    public void retirerJoueur(Joueur joueur) {
        joueurs.remove(joueur);
    }

    public void changerNumero(Joueur joueur, int numero) throws NumeroInvalideException {
        verifierNumero(joueur, numero);
        joueur.setNumero(numero);
    }

    private void verifierNumero(Joueur joueur, int numero) throws NumeroInvalideException {
        if (numero < 1 || numero > 99) throw new NumeroInvalideException(numero);
        for (Joueur autre : joueurs) {
            if (autre != joueur && autre.getNumero() == numero) throw new NumeroInvalideException(numero);
        }
    }

    /** Le plus petit numéro que personne ne porte. */
    public int prochainNumero() {
        int numero = 1;
        while (numeroPris(numero)) numero++;
        return numero;
    }

    private boolean numeroPris(int numero) {
        return joueurs.stream().anyMatch(j -> j.getNumero() == numero);
    }

    public List<Joueur> getJoueurs() {
        return Collections.unmodifiableList(joueurs);
    }

    // ----- Résultats de la phase de poules -----

    public void ajouterMatch(int bp, int bc) {
        matchsJoues++;
        butsMarques += bp;
        butsEncaisses += bc;
    }

    public void ajouterPoints(int points) {
        this.points += points;
    }

    /** Remet les résultats à zéro quand on annule le tirage. */
    void reinitialiser() {
        rangTirage = 0;
        points = 0;
        matchsJoues = 0;
        butsMarques = 0;
        butsEncaisses = 0;
    }

    /**
     * Compare des équipes de poules différentes, pour trouver les meilleurs deuxièmes :
     * points, puis différence de buts, puis buts marqués, puis rang du tirage.
     * Une valeur négative signifie que cette équipe passe devant l'autre.
     */
    @Override
    public int compareTo(Equipe autre) {
        int c = Integer.compare(autre.points, points);
        if (c == 0) c = Integer.compare(autre.getDifference(), getDifference());
        if (c == 0) c = Integer.compare(autre.butsMarques, butsMarques);
        if (c == 0) c = Integer.compare(rangTirage, autre.rangTirage);
        return c;
    }

    // ----- Accesseurs -----

    public String getNom() {
        return nomEquipe;
    }

    /** Réservé à Tournoi, qui vérifie que le nom est libre. */
    void setNom(String nomEquipe) {
        this.nomEquipe = nomEquipe;
    }

    public String getCouleur1() {
        return couleur1;
    }

    public void setCouleur1(String couleur1) {
        this.couleur1 = couleur1;
    }

    public String getCouleur2() {
        return couleur2;
    }

    public void setCouleur2(String couleur2) {
        this.couleur2 = couleur2;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public int getRangTirage() {
        return rangTirage;
    }

    void setRangTirage(int rangTirage) {
        this.rangTirage = rangTirage;
    }

    public int getPoints() {
        return points;
    }

    public int getMatchsJoues() {
        return matchsJoues;
    }

    public int getButsMarques() {
        return butsMarques;
    }

    public int getButsEncaisses() {
        return butsEncaisses;
    }

    public int getDifference() {
        return butsMarques - butsEncaisses;
    }

    @Override
    public String toString() {
        return nomEquipe;
    }
}
