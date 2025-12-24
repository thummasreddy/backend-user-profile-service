package com.corecircle.profile.repository;

import com.corecircle.profile.entity.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {
    
    Optional<Profile> findByUserId(UUID userId);
    
    Optional<Profile> findByHandleIgnoreCase(String handle);
    
    boolean existsByUserId(UUID userId);
    
    boolean existsByHandleIgnoreCase(String handle);
    
    @Query("SELECT p FROM Profile p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(p.handle) LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Profile> searchByNameOrHandle(@Param("query") String query, Pageable pageable);
    
    @Query("SELECT DISTINCT p FROM Profile p JOIN p.interests i WHERE i.interestType = com.corecircle.profile.entity.InterestType.INTEREST AND LOWER(i.name) LIKE LOWER(CONCAT('%', :interest, '%'))")
    Page<Profile> findByInterest(@Param("interest") String interest, Pageable pageable);
    
    @Query("SELECT DISTINCT p FROM Profile p JOIN p.interests i WHERE i.interestType = com.corecircle.profile.entity.InterestType.SKILL AND LOWER(i.name) LIKE LOWER(CONCAT('%', :skill, '%'))")
    Page<Profile> findBySkill(@Param("skill") String skill, Pageable pageable);
}
