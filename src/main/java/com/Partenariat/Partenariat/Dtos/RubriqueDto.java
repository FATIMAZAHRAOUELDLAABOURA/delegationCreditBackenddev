package com.Partenariat.Partenariat.Dtos;

import com.Partenariat.Partenariat.Entities.Rubrique;
import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.Partenariat.Partenariat.Entities.enums.TypeRubrique;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RubriqueDto {
    private Long idRubrique;
    private String nomRubrique;
    private TypeRubrique typeRubrique;
    private BigDecimal montantPropose;
    private Decision decision;
    private BigDecimal montantDelegue;
    private String typeBudget;
    private String refMarche;
    private BigDecimal engagementFinancier;

    public RubriqueDto(Rubrique r) {
        this.idRubrique = r.getIdRubrique();
        this.nomRubrique = r.getNomRubrique();
        this.typeRubrique = r.getTypeRubrique();
        this.montantPropose = r.getMontantPropose();
        this.montantDelegue = r.getMontantDelegue();
        this.typeBudget = r.getTypeBudget();
        this.refMarche = r.getRefMarche();
        this.engagementFinancier = r.getEngagementFinancier();
    }
}
