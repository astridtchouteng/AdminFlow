package be.adminflow.dossier.infrastructure.entity;

import be.adminflow.dossier.domain.StatutDossier;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "dossier")
public class DossierEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titre", nullable = false, unique = true)
    private String titre;

    @Column(name = "statut", nullable = false)
    @Enumerated(EnumType.STRING)
    private StatutDossier statut;

    public DossierEntity() {}

    public DossierEntity(Long id, String titre, StatutDossier statut) {
        this.id = id;
        this.titre = titre;
        this.statut = statut;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public StatutDossier getStatut() {
        return statut;
    }
}
