package com.chantingapp.repository;

import com.chantingapp.entity.ChantPreset;
import com.chantingapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChantPresetRepository extends JpaRepository<ChantPreset, Long> {

    List<ChantPreset> findByUserOrderBySortOrderAsc(User user);

    Optional<ChantPreset> findByIdAndUser(Long id, User user);

    void deleteByIdAndUser(Long id, User user);

    Optional<ChantPreset> findByUserAndIsDefaultTrue(User user);
}
