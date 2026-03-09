package com.Partenariat.Partenariat.Entities;

import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.Partenariat.Partenariat.Entities.enums.EtatDemande;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "demande")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Demande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDemande;
    private LocalDate dateCreation;
    @Enumerated(EnumType.STRING)
    private EtatDemande etat;
    @Enumerated(EnumType.STRING)
    private Decision decision;
    private String region;          // الجهة
    private String province;        // الإقليم
    private String projet;          // المشروع
    private String typeCentre;      // نوع المركز
    private String typeEngagement;  // نوع الالتزام
    private String typeBudgetGlobal;
    private String refDemande;
    private String annee = String.valueOf(java.time.Year.now().getValue());
    private Boolean suiviEnvoye = false;
    @Column(length = 2000)
    private String commentaire;
    private String etatAvancement;
    private String referenceConvention;
    private String situationImmobiliere;
    private String adresse;
    private String zone;
    private LocalDate dateDebutTravaux;
    private LocalDate dateFinTravaux;
    private LocalDate dateDelegation;
    @Column(name = "date_dernier_modif")
    private LocalDateTime dateDernierModif;
    // Créateur de la demande
   /* @ManyToOne
    @JoinColumn(name = "createur_id")
    private Utilisateur createur;*/
    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Rubrique> rubriques;
    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Opinion> opinions;

}
