package tournoi.modele;

import java.io.Serializable;
import java.util.List;

/** Un joueur d'une équipe. */
public class Joueur implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final List<String> POSTES = List.of("Gardien", "Défenseur", "Milieu", "Attaquant");

    private String nomJoueur;
    private String poste;
    private int numero;

    public Joueur(String nomJoueur, String poste, int numero) {
        this.nomJoueur = nomJoueur;
        this.poste = poste;
        this.numero = numero;
    }

    public String getNom() {
        return nomJoueur;
    }

    public void setNom(String nomJoueur) {
        this.nomJoueur = nomJoueur;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public int getNumero() {
        return numero;
    }

    /** Réservé à Equipe, qui vérifie que le numéro est libre. */
    void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return nomJoueur;
    }
}
