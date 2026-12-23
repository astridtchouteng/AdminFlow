package be.adminflow.dossier.infrastructure.converters;

import be.adminflow.dossier.domain.Dossier;
import be.adminflow.dossier.infrastructure.entity.DossierEntity;

public class DossierMapper {

    public static DossierEntity toEntity(Dossier dossier) {
        return new DossierEntity(dossier.id(), dossier.titre(), dossier.statut());
    }

    public static Dossier toDomain(DossierEntity entity) {
        return new Dossier(entity.getId(), entity.getTitre(), entity.getStatut());
    }
}
