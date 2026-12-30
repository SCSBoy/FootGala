package tournoi.modele;

/** À implémenter pour être prévenu quand le tournoi change. Le modèle ne connaît ainsi pas l'interface graphique. */
@FunctionalInterface
public interface EcouteurTournoi {

    void tournoiModifie();
}