package com.corecircle.profile.repository;

import com.corecircle.profile.entity.InterestType;
import com.corecircle.profile.entity.ProfileInterest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProfileInterestRepository extends JpaRepository<ProfileInterest, UUID> {
    
    List<ProfileInterest> findByProfileId(UUID profileId);
    
    List<ProfileInterest> findByProfileIdAndInterestType(UUID profileId, InterestType interestType);
    
    void deleteByProfileId(UUID profileId);
}
