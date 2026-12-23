package com.adoreaosenhor.adore_ao_senhor.domain.setlist;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SetlistRepository extends JpaRepository<Setlist, Long> {
    Optional<Setlist> findByNameIgnoreCase(String name);

    Boolean existsByInstitutionIdAndNameIgnoreCase(Long institutionId, String name);
}
