package be.adminflow.dossier.infrastructure.repository;

import be.adminflow.dossier.domain.StatutDossier;
import be.adminflow.dossier.infrastructure.entity.DossierEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface DossierJpaRepository extends JpaRepository<DossierEntity, Long> {

    @Modifying
    @Query("UPDATE DossierEntity d " +
            "SET d.statut = :cible " +
            "WHERE d.id = :id AND d.statut = :source")
    @Transactional
    int updateStatut(Long id, StatutDossier cible, StatutDossier source);
}
