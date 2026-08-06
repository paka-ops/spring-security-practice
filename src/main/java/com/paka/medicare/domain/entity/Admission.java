package com.paka.medicare.domain.entity;

import com.paka.medicare.domain.enumeration.StatutAdmission;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entité représentant une admission ou hospitalisation d'un patient dans un département.
 */
@Entity
@Table(name = "admissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "departement_id", nullable = false)
    private Departement departement;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "medecin_responsable_id", nullable = false)
    private Utilisateur medecinResponsable;

    @Column(name = "date_entree", nullable = false)
    private LocalDateTime dateEntree;

    @Column(name = "date_sortie_prevue")
    private LocalDateTime dateSortiePrevue;

    @Column(name = "date_sortie_reelle")
    private LocalDateTime dateSortieReelle;

    @Column(name = "numero_chambre")
    private String numeroChambre;

    @Column(name = "numero_lit")
    private String numeroLit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutAdmission statut;

    @Column(name = "motif_admission")
    private String motifAdmission;
}
