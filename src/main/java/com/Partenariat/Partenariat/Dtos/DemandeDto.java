package com.Partenariat.Partenariat.Dtos;

import com.Partenariat.Partenariat.Entities.Demande;
import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.Partenariat.Partenariat.Entities.enums.EtatDemande;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandeDto {
    private Long idDemande;
    private LocalDate dateCreation;
    private EtatDemande etat;
    private Decision decision;
    private String region;
    private String province;
    private String projet;
    private String typeCentre;
    private String typeEngagement;
    private String typeBudgetGlobal;
    private String refDemande;
    private String annee;
    private Boolean suiviEnvoye;
    private String commentaire;
    private String etatAvancement;
    private String referenceConvention;
    private String situationImmobiliere;
    private String adresse;
    private String zone;
    private LocalDate dateDebutTravaux;
    private LocalDate dateFinTravaux;
    private LocalDate dateDelegation;
    private LocalDateTime dateDernierModif;
    private List<RubriqueDto> rubriques;
    private List<OpinionDTO> opinions;
    public DemandeDto(Demande d) {
        this.idDemande = d.getIdDemande();
        this.dateCreation = d.getDateCreation();
        this.etat = d.getEtat();
        this.decision = d.getDecision();
        this.region = d.getRegion();
        this.province = d.getProvince();
        this.projet = d.getProjet();
        this.typeCentre = d.getTypeCentre();
        this.typeEngagement = d.getTypeEngagement();
        this.typeBudgetGlobal = d.getTypeBudgetGlobal();
        this.refDemande = d.getRefDemande();
        this.annee = d.getAnnee();
        this.suiviEnvoye = d.getSuiviEnvoye();
        this.commentaire = d.getCommentaire();
        this.etatAvancement = d.getEtatAvancement();
        this.referenceConvention = d.getReferenceConvention();
        this.situationImmobiliere = d.getSituationImmobiliere();
        this.adresse = d.getAdresse();
        this.zone = d.getZone();
        // Transformer la liste des rubriques en DTO
        if (d.getRubriques() != null) {
            this.rubriques = d.getRubriques().stream()
                    .map(RubriqueDto::new)
                    .collect(Collectors.toList());
        }
    }

}
