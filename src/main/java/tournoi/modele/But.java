package tournoi.modele;
import java.io.Serializable;
import tournoi.exception.MinuteInvalideException;
/** Un but : qui l'a marqué, pour quelle équipe et à quelle minute. */
public class But implements Serializable {

    private static final long serialVersionUID = 1L;
    private final int minute;
    private final boolean contreSonCamp;
    private final Joueur buteur;
    private final Equipe beneficiaire;
    public But(Joueur buteur, Equipe beneficiaire, int minute, boolean contreSonCamp)
    throws MinuteInvalideException {
        if (minute < 1 || minute > 120) throw new MinuteInvalideException(minute);
        this.buteur = buteur;
        this.beneficiaire = beneficiaire;
        this.minute = minute;
        this.contreSonCamp = contreSonCamp;
    }
    public int getMinute() {
        return minute;
    }
    public boolean estContreSonCamp() {
        return contreSonCamp;
    }
    public Joueur getButeur() {
        return buteur;
    }
    /** L'équipe au score de laquelle le but est ajouté. */
    public Equipe getBeneficiaire() {
        return beneficiaire;
    }
}