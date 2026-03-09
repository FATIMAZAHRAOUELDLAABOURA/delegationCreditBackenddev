package com.Partenariat.Partenariat.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtatRegionWordDTO {

    private String numero;   // fixe
    private String region;   // dynamique
    private String annee;    // dynamique
    private String date;     // calculée

    private List<RowDTO> investissements;
    private List<RowDTO> fonctionnement;
}
