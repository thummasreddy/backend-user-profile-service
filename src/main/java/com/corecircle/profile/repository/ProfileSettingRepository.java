package com.corecircle.profile.repository;

import com.corecircle.profile.entity.ProfileSetting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProfileSettingRepository extends JpaRepository<ProfileSetting, UUID> {
    
    List<ProfileSetting> findByProfileId(UUID profileId);
    
    Optional<ProfileSetting> findByProfileIdAndFieldName(UUID profileId, String fieldName);
    
    void deleteByProfileId(UUID profileId);
}
