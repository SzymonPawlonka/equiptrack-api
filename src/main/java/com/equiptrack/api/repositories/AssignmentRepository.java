package com.equiptrack.api.repositories;

import com.equiptrack.api.entities.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment,Long> {
    List<Assignment> findAllByUserById(Long userId);
    Optional<Assignment> findByAssetIdAndReturnDateIsNull(Long assetId);
}
