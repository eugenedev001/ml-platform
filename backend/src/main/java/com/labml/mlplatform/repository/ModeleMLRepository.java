package com.labml.mlplatform.repository;

import com.labml.mlplatform.entity.ModeleML;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModeleMLRepository extends JpaRepository<ModeleML, Long> {
}
