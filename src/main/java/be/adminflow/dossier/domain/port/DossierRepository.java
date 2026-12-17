package be.adminflow.dossier.domain.port;

import be.adminflow.dossier.domain.Dossier;

public interface DossierRepository {

    Dossier save(Dossier dossier);
    Dossier findById(Long id);
}
