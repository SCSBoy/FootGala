# Tournoi de football, projet INF2328
Application Java Swing pour organiser un tournoi : poules, tableau final,
tirs au but, statistiques.
## Lancer le projet
19 / 24
Prérequis : Java 17 ou plus récent.
1. Télécharger le JAR depuis la page Releases
2. Lancer : java -jar tournoi-football.jar
Depuis le code source : mvn package
Lancer les tests : mvn test
## Captures d'écran
(phase de poules, saisie du score, tableau final, palmarès)
## Répartition du travail
| Membre | Compte GitHub | Partie du code |
| --- | --- | --- |
| EKLU Charly Yayra | SCSBoy | Paramètres, qualification, tableau final |
| ACOTIE SAM | Sam ACOTIE | Équipes, joueurs, tirage, tournoi |
| DUEVI-TSIBIAKU Bertille | KokoBertille | Matchs, poules, classement, statistiques |
| AMEDODZI Kokou Mawufe | AMEDODZI KOKOU MAWUFE | Fenêtre, thème, sauvegarde, palmarès |

## Architecture 
```mermaid
classDiagram
    class Tournoi {
        -numero int
        -nom String
        -date LocalDate
        +genererPoules()
        +genererTableauFinal()
    }
    class ParametresTournoi {
        -nbEquipesTotal int
        -nbEquipesParPoule int
        +validerFormat(strategie)
    }
    class StrategieQualification {
        <<interface>>
        +selectionnerQualifies(poules) List~Equipe~
        +calculerNbQualifies(nbPoules) int
    }
    class Top2ParPoule
    class PremiersEtMeilleursDeuxiemes {
        -nbMeilleursDeuxiemes int
    }
    class Sauvegarde {
        <<interface>>
        +sauvegarder(tournoi, chemin)
        +charger(chemin) Tournoi
    }
    class SauvegardeFichier
    class CritereDepartage {
        <<interface>>
        +departager(a, b, matchs) int
    }
    class Critere {
        <<enumeration>>
        POINTS
        DIFF_BUTS
        BUTS_MARQUES
        CONFRONTATION_DIRECTE
        RANG_TIRAGE
    }
    class Poule {
        -nomPoule String
        +ajouterEquipe(equipe)
        +genererCalendrier(premierNumero)
        +getClassement() List~Equipe~
    }
    class TableauFinal {
        -nomPhaseCourante String
        +genererTourSuivant()
        +getVainqueur() Equipe
        +getMatchs() List~MatchElimination~
    }
    class Equipe {
        -nomEquipe String
        -couleur1 String
        -couleur2 String
        -motif String
        -rangTirage int
        -points int
        -matchsJoues int
        -butsMarques int
        -butsEncaisses int
        +ajouterMatch(bp, bc)
        +ajouterPoints(points)
        +compareTo(autre) int
    }
    class Joueur {
        -nomJoueur String
        -poste String
        -numero int
        +getNom() String
    }
    class But {
        -minute int
        -contreSonCamp boolean
    }
    class Match {
        <<abstract>>
        #numero int
        #scoreA int
        #scoreB int
        #estJoue boolean
        +enregistrerScore(scoreA, scoreB, buts)
        #appliquerResultat()*
        +getVainqueur()* Equipe
    }
    class MatchPoule {
        -journee int
    }
    class MatchElimination {
        -tour String
        +setSeanceTirAuBut(tirsA, tirsB)
    }
    class TirAuBut {
        -tirsEquipeA int
        -tirsEquipeB int
        +estEquipeAVainqueur() boolean
    }

    Tournoi "1" *-- "1" ParametresTournoi
    Tournoi "1" *-- "*" Poule
    Tournoi "1" *-- "0..1" TableauFinal
    Tournoi --> "1" StrategieQualification
    StrategieQualification <|.. Top2ParPoule
    StrategieQualification <|.. PremiersEtMeilleursDeuxiemes
    Sauvegarde ..> Tournoi
    Sauvegarde <|.. SauvegardeFichier
    Poule "1" o-- "*" Equipe
    Poule "1" *-- "*" MatchPoule
    Poule --> "*" CritereDepartage
    CritereDepartage <|.. Critere
    Equipe "1" *-- "*" Joueur
    Match "*" --> "2" Equipe
    Match "1" *-- "*" But
    But "*" --> "1" Joueur : buteur
    But "*" --> "1" Equipe : bénéficiaire
    Match <|-- MatchPoule
    Match <|-- MatchElimination
    TableauFinal "1" *-- "*" MatchElimination
    MatchElimination "1" *-- "0..1" TirAuBut
```