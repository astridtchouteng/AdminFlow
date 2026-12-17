package be.adminflow.dossier.infrastructure.repository;

import be.adminflow.dossier.infrastructure.entity.DossierEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DossierJpaRepository extends JpaRepository<DossierEntity, Long> {
}
