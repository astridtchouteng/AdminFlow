package be.adminflow.dossier.domain;

public enum StatutDossier {

    OUVERT,
    SOUMIS,
    VALIDE,
    REJETE;

    public boolean peutPasserA(StatutDossier cible) {

        return switch (this) {
            case OUVERT -> cible == SOUMIS;
            case SOUMIS -> cible == VALIDE || cible == REJETE || cible == OUVERT;
            case VALIDE -> cible == OUVERT;
            case REJETE -> false;
        };
    }



}
