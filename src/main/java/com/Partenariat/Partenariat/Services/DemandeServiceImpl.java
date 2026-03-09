package com.Partenariat.Partenariat.Services;

import com.Partenariat.Partenariat.Dtos.DemandeDto;
import com.Partenariat.Partenariat.Dtos.RubriqueDto;
import com.Partenariat.Partenariat.Entities.Demande;
import com.Partenariat.Partenariat.Entities.Rubrique;
import com.Partenariat.Partenariat.Entities.User;
import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.Partenariat.Partenariat.Entities.enums.EtatDemande;
import com.Partenariat.Partenariat.Repositories.DemandeRepository;
import com.Partenariat.Partenariat.Repositories.RubriqueRepository;
import com.Partenariat.Partenariat.Repositories.UserRepository;
import com.Partenariat.Partenariat.configuration.JwtUtil;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class DemandeServiceImpl implements DemandeService {

    private final DemandeRepository demandeRepository;
    private final UserRepository userRepository;
    private RubriqueRepository rubriqueRepo;
    private final JwtUtil jwtUtil;

    public DemandeServiceImpl(DemandeRepository demandeRepository, UserRepository userRepository,RubriqueRepository rubriqueRepo, JwtUtil jwtUtil) {
        this.demandeRepository = demandeRepository;
        this.userRepository = userRepository;
        this.rubriqueRepo=rubriqueRepo;
        this.jwtUtil = jwtUtil;
    }


    @Override
    public Demande creerDemande(Demande demande) {
        // Date de création
        demande.setDateCreation(LocalDate.now());

        // État par défaut
        if (demande.getEtat() == null) {
            demande.setEtat(EtatDemande.BROUILLON);
        }

        if (demande.getRubriques() != null) {
            demande.getRubriques().forEach(r -> {
                r.setDemande(demande);            // relier la rubrique
            });
        }

        return demandeRepository.save(demande);
    }

    @Override
    public Demande getDemande(Long id) {
        return demandeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Demande> getAllDemandes(HttpServletRequest request) {
        String email = jwtUtil.extractUsernameFromRequest(request);
        User user = userRepository.findByEmail(email).orElseThrow();
        List<Demande> demandes = new ArrayList<>();

        switch (user.getRole()) {
            case ADMIN:
                // ADMIN voit toutes les demandes
                demandes = demandeRepository.findAll();
                break;

            case CENTRALE:
                // CENTRALE voit toutes les demandes aussi
                demandes = demandeRepository.findAll();
                break;
            case DIRECTEUR:
                // CENTRALE voit toutes les demandes aussi
                demandes = demandeRepository.findAll();
                break;

            case COORDINATEUR:
                // COORDINATEUR voit seulement les demandes de sa région
                demandes = demandeRepository.findByRegion(user.getRegion());
                break;

            default:
                // Si aucun rôle connu, renvoyer vide ou lancer exception
                demandes = Collections.emptyList();
                break;
        }

        return demandes;
    }

    @Override
    public Demande updateByCentral(Long id, Demande updatedDemande) {
                        Demande existing = demandeRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));

                        // 🔹 Mettre à jour les champs simples
                        existing.setTypeEngagement(updatedDemande.getTypeEngagement());
                        existing.setTypeCentre(updatedDemande.getTypeCentre());
                        existing.setProjet(updatedDemande.getProjet());
                        existing.setTypeBudgetGlobal(updatedDemande.getTypeBudgetGlobal());
                        existing.setDateDelegation(updatedDemande.getDateDelegation());

                        // 🔹 Mettre à jour toutes les rubriques liées à cette demande
                        if (updatedDemande.getRubriques() != null) {
                            for (Rubrique updatedRubrique : updatedDemande.getRubriques()) {
                                Rubrique existingRubrique = existing.getRubriques().stream()
                                        .filter(r -> r.getIdRubrique().equals(updatedRubrique.getIdRubrique()))
                                        .findFirst()
                                        .orElse(null);
                                if (existingRubrique != null) {
                                    existingRubrique.setDecision(updatedRubrique.getDecision());
                                    existingRubrique.setMontantDelegue(updatedRubrique.getMontantDelegue());
                                    existingRubrique.setTypeBudget(updatedRubrique.getTypeBudget());
                                } else {
                                    // Optionnel : si la rubrique n'existe pas encore, l'ajouter
                                    updatedRubrique.setDemande(existing);
                                    existing.getRubriques().add(updatedRubrique);
                                }
                            }
                        }

                        return demandeRepository.save(existing);
    }

    @Override
    public Demande mettreAJourDemande(Long id, Demande updated) {

        Demande exist = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        // 🔹 1. Mise à jour des champs simples
        exist.setCommentaire(updated.getCommentaire());
        exist.setRegion(updated.getRegion());
        exist.setProvince(updated.getProvince());
        exist.setProjet(updated.getProjet());
        exist.setTypeCentre(updated.getTypeCentre());
        exist.setTypeEngagement(updated.getTypeEngagement());
        exist.setZone(updated.getZone());
        exist.setEtatAvancement(updated.getEtatAvancement());
        exist.setAdresse(updated.getAdresse());
        exist.setReferenceConvention(updated.getReferenceConvention());
        exist.setCommentaire(updated.getCommentaire());
        exist.setSituationImmobiliere(updated.getSituationImmobiliere());

        // 🔹 2. Mise à jour des rubriques
        List<Rubrique> existingRubriques = exist.getRubriques();

        // ---- supprimer les rubriques absentes dans updated ----
        existingRubriques.removeIf(r ->
                updated.getRubriques().stream()
                        .noneMatch(ur -> ur.getIdRubrique() != null &&
                                ur.getIdRubrique().equals(r.getIdRubrique()))
        );

        // ---- ajouter / mettre à jour ----
        for (Rubrique ur : updated.getRubriques()) {

            if (ur.getIdRubrique() != null) {
                // 🔹 Mise à jour rubrique existante
                existingRubriques.stream()
                        .filter(r -> r.getIdRubrique().equals(ur.getIdRubrique()))
                        .findFirst()
                        .ifPresent(r -> {
                            r.setNomRubrique(ur.getNomRubrique());
                            r.setMontantPropose(ur.getMontantPropose());
                            r.setMontantDelegue(ur.getMontantDelegue());
                            r.setTypeRubrique(ur.getTypeRubrique());
                            r.setTypeBudget(ur.getTypeBudget());
                            r.setRefMarche(ur.getRefMarche());
                            r.setEngagementFinancier(ur.getEngagementFinancier());
                        });

            } else {
                // 🔹 Nouvelle rubrique
                ur.setDemande(exist);
                existingRubriques.add(ur);
            }
        }
        exist.setDateDernierModif(LocalDateTime.now());

        return demandeRepository.save(exist);
    }

    @Override
    public void supprimerDemande(Long id) {
        if (!demandeRepository.existsById(id)) {
            throw new EntityNotFoundException("Demande avec ID " + id + " non trouvée");
        }
        demandeRepository.deleteById(id);
    }

    @Override
    public void validerDemande(Long id) {
        Demande demande = demandeRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Demande non trouvée"));

            demande.setDecision(Decision.VALIDEE);
            demandeRepository.save(demande);
    }

    @Override
    public void rejeterDemande(Long id) {
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));
        demande.setDecision(Decision.REJETEE);
        demandeRepository.save(demande);
    }

    public void changerDecision(Long id, Decision decision) {
        Demande d = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        d.setDecision(decision);
        demandeRepository.save(d);
    }

    // Récupérer tous les projets validés
    public List<Demande> getProjetsValides() {
        return demandeRepository.findAll()
                .stream()
                .filter(d -> d.getDecision() == Decision.VALIDEE)
                .collect(Collectors.toList());
    }
    public Demande saveSuivi(Long id, Demande newData) {

        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));

        // 🔹 Mettre à jour les rubriques
        if (newData.getRubriques() != null) {
            demande.getRubriques().forEach(r -> {
                newData.getRubriques().forEach(nr -> {
                    if (nr.getIdRubrique().equals(r.getIdRubrique())) {
                        r.setRefMarche(nr.getRefMarche());
                        r.setEngagementFinancier(nr.getEngagementFinancier());
                    }
                });
            });
        }

        // 🔹 Mettre à jour les dates de travaux
        if (newData.getDateDebutTravaux() != null) {
            demande.setDateDebutTravaux(newData.getDateDebutTravaux());
        }
        if (newData.getDateFinTravaux() != null) {
            demande.setDateFinTravaux(newData.getDateFinTravaux());
        }

        // 🔹 Mettre à jour la date du dernier modification
        demande.setDateDernierModif(LocalDateTime.now());

        return demandeRepository.save(demande);
    }


    @Override
    public Demande updateEtat(Long id, EtatDemande nouvelEtat) {
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));
        demande.setEtat(nouvelEtat);
        demande.setDecision(null);
        return demandeRepository.save(demande);
    }

    public Demande updateSuiviEnvoye(Long idDemande, boolean envoye) {
        Demande demande = demandeRepository.findById(idDemande)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        demande.setSuiviEnvoye(envoye);
        return demandeRepository.save(demande);
    }

    public List<Demande> getDemandesAvecSuiviEnvoye() {
        return demandeRepository.findBySuiviEnvoyeTrue();
    }

    public boolean existsById(Long id) {
        return demandeRepository.existsById(id);
    }
    public Map<String, Object> getEtat(String region, String annee) {
        BigDecimal total = rubriqueRepo.sumTotalDelegue(region, annee);
        BigDecimal invest = rubriqueRepo.sumInvestissement(region, annee);
        BigDecimal fonct = rubriqueRepo.sumFonctionnement(region, annee);

        // 🔥 Charger les rubriques
        List<Rubrique> rubriques = rubriqueRepo.findRubriquesByRegionAndYear(region, annee);
        List<RubriqueDto> rubriquesDTO = rubriques.stream()
                .map(RubriqueDto::new)
                .collect(Collectors.toList());

        // 🔥 Récupérer les demandes
        List<Demande> demandes = demandeRepository.findByRegionAndAnnee(region, annee);

        // 🔥 Garder seulement les demandes VALIDÉES
        List<DemandeDto> demandesDTO = demandes.stream()
                .filter(d -> d.getDecision() == Decision.VALIDEE)   // <-- ici
                .map(DemandeDto::new)
                .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        response.put("region", region);
        response.put("annee", annee);
        response.put("totalDelegue", total != null ? total : BigDecimal.ZERO);
        response.put("investissement", invest != null ? invest : BigDecimal.ZERO);
        response.put("fonctionnement", fonct != null ? fonct : BigDecimal.ZERO);
        response.put("demandes", demandesDTO);
        response.put("rubriques", rubriquesDTO);

        return response;
    }









}
