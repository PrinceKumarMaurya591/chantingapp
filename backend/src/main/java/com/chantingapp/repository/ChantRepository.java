package com.chantingapp.repository;

import com.chantingapp.entity.Chant;
import com.chantingapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChantRepository extends JpaRepository<Chant, Long> {

    List<Chant> findByUserOrderByChantDateDesc(User user);

    List<Chant> findByUserAndChantDateBetweenOrderByChantDateDesc(
            User user, LocalDateTime startDate, LocalDateTime endDate);

    Optional<Chant> findByIdAndUser(Long id, User user);

    long countByUser(User user);

    @Query("SELECT COALESCE(SUM(c.completedCount), 0) FROM Chant c WHERE c.user = :user")
    long sumCompletedCountByUser(@Param("user") User user);

    @Query("SELECT COALESCE(SUM(c.completedCount), 0) FROM Chant c WHERE c.user = :user AND c.chantDate >= :startDate")
    long sumCompletedCountByUserSince(@Param("user") User user, @Param("startDate") LocalDateTime startDate);

    @Query("SELECT c FROM Chant c WHERE c.user = :user AND c.chantDate >= :startDate ORDER BY c.chantDate DESC")
    List<Chant> findRecentChantsByUser(@Param("user") User user, @Param("startDate") LocalDateTime startDate);

    @Query("SELECT DISTINCT c.chantName FROM Chant c WHERE c.user = :user ORDER BY c.chantName")
    List<String> findDistinctChantNamesByUser(@Param("user") User user);

    @Query("SELECT c.chantName, SUM(c.completedCount) as total FROM Chant c WHERE c.user = :user GROUP BY c.chantName ORDER BY total DESC")
    List<Object[]> getChantNameTotalsByUser(@Param("user") User user);
}
