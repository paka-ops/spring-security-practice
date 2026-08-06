package com.paka.medicare.domain.entity;

import com.paka.medicare.domain.enumeration.StatutExamen;
import com.paka.medicare.domain.enumeration.TypeExamen;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entité représentant une prescription d'examen complémentaire (imagerie, analyse de sang, etc.).
 */
@Entity
@Table(name = "examens_medicaux")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class ExamenMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "dossier_medical_id", nullable = false)
    private DossierMedical dossierMedical;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_examen", nullable = false)
    private TypeExamen typeExamen;

    @Column(name = "nom_examen", nullable = false)
    private String nomExamen;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "medecin_demandeur_id", nullable = false)
    private Utilisateur medecinDemandeur;

    @Column(name = "date_demande", nullable = false)
    private LocalDateTime dateDemande;

    @Column(name = "date_resultat")
    private LocalDateTime dateResultat;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutExamen statut;

    @Column(length = 3000)
    private String resultat;

    @Column(length = 1000)
    private String commentaires;
}
