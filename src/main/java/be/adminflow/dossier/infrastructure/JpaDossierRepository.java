package be.adminflow.dossier.infrastructure;

import be.adminflow.dossier.domain.Dossier;
import be.adminflow.dossier.domain.StatutDossier;
import be.adminflow.dossier.domain.port.DossierRepository;
import be.adminflow.dossier.infrastructure.converters.DossierMapper;
import be.adminflow.dossier.infrastructure.repository.DossierJpaRepository;
import org.springframework.stereotype.Repository;

@Repository // couche de persistence (JPA), les exceptions sont traduites par Spring en DataAccessException
public class JpaDossierRepository implements DossierRepository {

    private final DossierJpaRepository repository;

    public JpaDossierRepository(DossierJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Dossier save(Dossier dossier) {
        return DossierMapper.toDomain(repository.save(DossierMapper.toEntity(dossier)));
    }

    @Override
    public Dossier findById(Long id) {

        return repository.findById(id)
                .map(DossierMapper::toDomain)
                .orElse(null);
    }

    @Override
    public boolean changerStatut(Long id, StatutDossier cible, StatutDossier source) {
        return repository.updateStatut(id, cible, source) > 0;
    }
}
