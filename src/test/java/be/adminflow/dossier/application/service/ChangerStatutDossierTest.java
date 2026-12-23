package be.adminflow.dossier.application.service;

import be.adminflow.dossier.domain.Dossier;
import be.adminflow.dossier.domain.StatutDossier;
import be.adminflow.dossier.domain.exception.TransitionInterditeException;
import be.adminflow.dossier.domain.port.DossierRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@Testcontainers
class ChangerStatutDossierTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17"); // même image

    @Autowired
    ChangerStatutDossier service;
    @Autowired
    DossierRepository repository;

    @Test
    void deux_decisions_concurrentes_une_seule_gagne() throws Exception {
        try (ExecutorService pool = Executors.newFixedThreadPool(2)) {
            for (int i = 0; i < 50; i++) {
                Long id = repository.save(new Dossier(null, "Dossier-" + i, StatutDossier.SOUMIS)).id();

                CountDownLatch depart = new CountDownLatch(1);
                Callable<Boolean> valider = () -> { depart.await(); return tente(id, StatutDossier.VALIDE); };
                Callable<Boolean> rejeter = () -> { depart.await(); return tente(id, StatutDossier.REJETE); };

                Future<Boolean> a = pool.submit(valider);
                Future<Boolean> b = pool.submit(rejeter);
                depart.countDown();   // ① libérer les deux threads en même temps

                int succes = (a.get() ? 1 : 0) + (b.get() ? 1 : 0);
                assertThat(succes).as("dossier %d", i).isEqualTo(1); // ②
            }
        }
    }

    // true si l'appel a réussi, false s'il a été refusé
    private boolean tente(Long id, StatutDossier cible) {
        try {
            service.changerStatut(id, cible);
            return true;
        } catch (TransitionInterditeException e) {
            return false;
        }
    }
}