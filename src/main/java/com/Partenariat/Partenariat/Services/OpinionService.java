package com.Partenariat.Partenariat.Services;

import com.Partenariat.Partenariat.Dtos.OpinionDTO;
import com.Partenariat.Partenariat.Entities.Opinion;

import java.util.List;

public interface OpinionService {
    OpinionDTO ajouterOpinion(Long demandeId, OpinionDTO dto);
}
