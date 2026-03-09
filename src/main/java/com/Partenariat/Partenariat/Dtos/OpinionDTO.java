package com.Partenariat.Partenariat.Dtos;

import com.Partenariat.Partenariat.Entities.enums.Decision;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OpinionDTO {
    private Long idOpinion;

    private String commentaire;

    private String decision;

    private BigDecimal montantPropose;

    private LocalDateTime dateOpinion;

    private Boolean visible;

    private Long userId;
    private String username;

    private Long demandeId;
}
