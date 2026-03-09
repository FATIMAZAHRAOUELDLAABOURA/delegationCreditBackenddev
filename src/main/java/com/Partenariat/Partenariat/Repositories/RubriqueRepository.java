package com.Partenariat.Partenariat.Repositories;

import com.Partenariat.Partenariat.Entities.Rubrique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface RubriqueRepository extends JpaRepository<Rubrique, Long> {
    @Query("""
        SELECT SUM(r.montantDelegue)
        FROM Rubrique r
        WHERE r.demande.region = :region
          AND r.demande.annee = :annee
    """)
    BigDecimal sumTotalDelegue(@Param("region") String region,
                               @Param("annee") String annee);

    @Query("""
        SELECT SUM(r.montantDelegue)
        FROM Rubrique r
        WHERE r.demande.region = :region
          AND r.demande.annee = :annee
          AND r.typeRubrique = com.Partenariat.Partenariat.Entities.enums.TypeRubrique.INVESTISSEMENT
    """)
    BigDecimal sumInvestissement(@Param("region") String region,
                                 @Param("annee") String annee);

    @Query("""
        SELECT SUM(r.montantDelegue)
        FROM Rubrique r
        WHERE r.demande.region = :region
          AND r.demande.annee = :annee
          AND r.typeRubrique = com.Partenariat.Partenariat.Entities.enums.TypeRubrique.FONCTIONNEMENT
    """)
    BigDecimal sumFonctionnement(@Param("region") String region,
                                 @Param("annee") String annee);

    @Query("""
        SELECT r
        FROM Rubrique r
        WHERE r.demande.region = :region
          AND r.demande.annee = :annee
    """)
    List<Rubrique> findRubriquesByRegionAndYear(@Param("region") String region,
                                                @Param("annee") String annee);


}


