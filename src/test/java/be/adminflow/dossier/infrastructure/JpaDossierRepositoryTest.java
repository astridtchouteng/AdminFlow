package be.adminflow.dossier.infrastructure;

import be.adminflow.dossier.domain.Dossier;
import be.adminflow.dossier.domain.StatutDossier;
import be.adminflow.dossier.domain.port.DossierRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers // permet de lancer un conteneur
class JpaDossierRepositoryTest {

    @Container
    @ServiceConnection // transmet la variable d'environnement POSTGRES_URL'
    static PostgreSQLContainer postgreSQLContainer = new PostgreSQLContainer("postgres:17");

    @Autowired
    DossierRepository repository;

    @Test
    void sauvegarde_puis_relit_un_dossier() {
        Dossier enregistre = repository.save(new Dossier(null, "Permis", StatutDossier.OUVERT));

        Dossier relu = repository.findById(enregistre.id());

        assertThat(relu).isEqualTo(enregistre);
    }

}