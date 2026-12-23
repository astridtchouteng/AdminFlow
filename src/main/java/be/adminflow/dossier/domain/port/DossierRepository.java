package be.adminflow.dossier.domain.port;

import be.adminflow.dossier.domain.Dossier;
import be.adminflow.dossier.domain.StatutDossier;

public interface DossierRepository {

    Dossier save(Dossier dossier);
    Dossier findById(Long id);
    boolean changerStatut(Long id, StatutDossier cible, StatutDossier source);
}
