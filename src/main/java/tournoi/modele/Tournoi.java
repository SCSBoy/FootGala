package tournoi.modele;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import tournoi.exception.EquipeEnDoubleException;
import tournoi.exception.NomInvalideException;
import tournoi.exception.TournoiException;

/**
 * Le tournoi : point d'entrée du modèle pour l'interface graphique.
 * Pour l'instant, il gère l'inscription des équipes. Les poules arrivent à l'étape 2.
 */
public class Tournoi implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int numero;
    private String nom;
    private final LocalDate date;
    private final List<Equipe> equipes = new ArrayList<>();

    /** transient : les écouteurs sont des fenêtres, on ne les enregistre pas dans le fichier. */
    private transient List<EcouteurTournoi> ecouteurs;

    public Tournoi(int numero, String nom) {
        this.numero = numero;
        this.nom = nom;
        this.date = LocalDate.now();
    }

    // ----- Équipes -----

    public void ajouterEquipe(Equipe e) throws TournoiException {
        verifierNom(e, e.getNom());
        equipes.add(e);
        signalerModification();
    }

    public void retirerEquipe(Equipe e) {
        equipes.remove(e);
        signalerModification();
    }

    public void renommerEquipe(Equipe e, String nouveauNom) throws TournoiException {
        String propre = nouveauNom.trim();
        verifierNom(e, propre);
        e.setNom(propre);
        signalerModification();
    }

    private void verifierNom(Equipe equipe, String nomEquipe) throws TournoiException {
        if (nomEquipe.isBlank()) throw new NomInvalideException();
        for (Equipe autre : equipes) {
            if (autre != equipe && autre.getNom().equalsIgnoreCase(nomEquipe)) {
                throw new EquipeEnDoubleException(nomEquipe);
            }
        }
    }

    // ----- Écouteurs -----

    public void ajouterEcouteur(EcouteurTournoi ecouteur) {
        if (ecouteurs == null) ecouteurs = new ArrayList<>();
        ecouteurs.add(ecouteur);
    }

    /** Prévient les écouteurs. La liste vaut null après un chargement, car elle est transient. */
    public void signalerModification() {
        if (ecouteurs == null) return;
        for (EcouteurTournoi e : List.copyOf(ecouteurs)) e.tournoiModifie();
    }

    // ----- Accesseurs -----

    public int getNumero() {
        return numero;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
        signalerModification();
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Equipe> getEquipes() {
        return Collections.unmodifiableList(equipes);
    }
}
