package com.Partenariat.Partenariat.Repositories;

import com.Partenariat.Partenariat.Entities.Demande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandeRepository extends JpaRepository<Demande, Long> {
    List<Demande> findBySuiviEnvoyeTrue();
    List<Demande> findByRegion(String region);
    List<Demande> findByRegionAndAnnee(String region, String annee);
}
