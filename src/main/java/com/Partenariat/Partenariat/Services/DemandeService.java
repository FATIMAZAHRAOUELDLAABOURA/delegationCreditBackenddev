package com.Partenariat.Partenariat.Services;

import com.Partenariat.Partenariat.Entities.Demande;
import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.Partenariat.Partenariat.Entities.enums.EtatDemande;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;


public interface DemandeService {
    Demande creerDemande(Demande demande);       // ✅ prend un paramètre
    Demande getDemande(Long id);
    List<Demande> getAllDemandes(HttpServletRequest request);
    Demande updateByCentral(Long id, Demande updatedDemande);
    Demande mettreAJourDemande(Long id, Demande demande);
    void supprimerDemande(Long id);
    void validerDemande(Long id);
    void rejeterDemande(Long id);
    void changerDecision(Long id, Decision decision);
    List<Demande> getProjetsValides();
    Demande saveSuivi(Long id, Demande newData);
    Demande updateEtat(Long id, EtatDemande nouvelEtat);
    Demande updateSuiviEnvoye(Long idDemande, boolean envoye);
    List<Demande> getDemandesAvecSuiviEnvoye();
    Map<String, Object> getEtat(String region, String annee);
}

