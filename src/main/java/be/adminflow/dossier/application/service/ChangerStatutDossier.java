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

    public void changerStatut(Long id, StatutDossier cible) {

        Dossier dossierLu = repository.findById(id);
        if (repository.changerStatut(id, cible, dossierLu.statut())) {
            repository.findById(id);
            return;
        }
        throw new TransitionInterditeException(dossierLu.statut(), cible);
    }
}
