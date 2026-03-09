package com.Partenariat.Partenariat.Entities;

import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.Partenariat.Partenariat.Entities.enums.TypeRubrique;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "rubrique")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rubrique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRubrique;

    private String nomRubrique; // ✅ nom en arabe enregistré

    @Enumerated(EnumType.STRING)
    private TypeRubrique typeRubrique; // ✅ nouveau champ (FONCTIONNEMENT / INVESTISSEMENT)

    @Column(precision = 15, scale = 2)
    private BigDecimal montantPropose;

    @Enumerated(EnumType.STRING)
    private Decision decision;

    @Column(precision = 15, scale = 2)
    private BigDecimal montantDelegue;

    private String typeBudget;

    @Column(length = 255)
    private String refMarche; // مرجع الصفقة

    @Column(precision = 15, scale = 2)
    private BigDecimal engagementFinancier;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "demande_id")
    @JsonBackReference
    private Demande demande;
}

