package be.adminflow.dossier.domain.exception;

import be.adminflow.dossier.domain.StatutDossier;

public class TransitionInterditeException extends RuntimeException {

    public TransitionInterditeException(StatutDossier source, StatutDossier cible) {
        super("Transition interdite de " + source + " à " + cible);
    }
}
