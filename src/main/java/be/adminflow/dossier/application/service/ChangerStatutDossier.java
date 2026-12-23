package be.adminflow.dossier.application.service;

import be.adminflow.dossier.domain.Dossier;
import be.adminflow.dossier.domain.StatutDossier;
import be.adminflow.dossier.domain.exception.TransitionInterditeException;
import be.adminflow.dossier.domain.port.DossierRepository;
import org.springframework.stereotype.Service;

@Service
public class ChangerStatutDossier {

    private final DossierRepository repository;

    public ChangerStatutDossier(DossierRepository repository) {
        this.repository = repository;
    }

    public Dossier changerStatut(Long id, StatutDossier cible) {

        Dossier dossierLu = repository.findById(id);
        if (!dossierLu.statut().peutPasserA(cible)) {
            throw new TransitionInterditeException(dossierLu.statut(), cible);
        }
        if (repository.changerStatut(id, cible, dossierLu.statut())) {
            return repository.findById(id);
        }
        throw new TransitionInterditeException(dossierLu.statut(), cible);
    }
}
