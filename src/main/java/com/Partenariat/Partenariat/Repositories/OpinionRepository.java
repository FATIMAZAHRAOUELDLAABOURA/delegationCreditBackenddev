package com.Partenariat.Partenariat.Repositories;

import com.Partenariat.Partenariat.Entities.Demande;
import com.Partenariat.Partenariat.Entities.Opinion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OpinionRepository extends JpaRepository<Opinion, Long> {
}
