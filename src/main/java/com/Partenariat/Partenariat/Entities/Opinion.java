package com.Partenariat.Partenariat.Entities;


import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "opinion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Opinion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOpinion;

    @Column(length = 2000, nullable = false)
    private String commentaire;

    @Column(length = 2000, nullable = false)
    private String decision;

    @Column(precision = 15, scale = 2)
    private BigDecimal montantPropose;

    private LocalDateTime dateOpinion;

    private Boolean visible = true;

    @ManyToOne
    @JoinColumn(name = "demande_id", nullable = false)
    @JsonBackReference
    private Demande demande;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private User user;
}

