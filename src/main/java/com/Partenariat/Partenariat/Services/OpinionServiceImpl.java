package com.Partenariat.Partenariat.Services;

import com.Partenariat.Partenariat.Dtos.OpinionDTO;
import com.Partenariat.Partenariat.Entities.Demande;
import com.Partenariat.Partenariat.Entities.Opinion;
import com.Partenariat.Partenariat.Entities.User;
import com.Partenariat.Partenariat.Repositories.DemandeRepository;
import com.Partenariat.Partenariat.Repositories.OpinionRepository;
import com.Partenariat.Partenariat.Repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class OpinionServiceImpl implements OpinionService{


    private final OpinionRepository opinionRepository;
    private final DemandeRepository demandeRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public OpinionServiceImpl(OpinionRepository opinionRepository, DemandeRepository demandeRepository,UserRepository userRepository,ModelMapper modelMapper) {
        this.opinionRepository = opinionRepository;
        this.demandeRepository = demandeRepository;
        this.userRepository=userRepository;
        this.modelMapper=modelMapper;
    }


    public OpinionDTO ajouterOpinion(Long demandeId, OpinionDTO dto) {

        // 1️⃣ Charger la demande
        Demande demande = demandeRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        // 2️⃣ Récupérer l'utilisateur connecté (email)
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();


        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        // 3️⃣ Construire l'opinion
        Opinion opinion = Opinion.builder()
                .commentaire(dto.getCommentaire())
                .decision(dto.getDecision())
                .montantPropose(dto.getMontantPropose())
                .dateOpinion(LocalDateTime.now())
                .visible(true)
                .demande(demande)
                .user(user)
                .build();

        // 4️⃣ Sauvegarder
        Opinion saved = opinionRepository.save(opinion);

        // ✅ ModelMapper ici
        return modelMapper.map(saved, OpinionDTO.class);
    }




}
