package com.corecircle.profile.service;

import com.corecircle.profile.dto.*;
import com.corecircle.profile.entity.*;
import com.corecircle.profile.exception.ProfileException;
import com.corecircle.profile.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileSettingRepository settingRepository;
    private final ProfileInterestRepository interestRepository;

    private static final List<String> DEFAULT_FIELDS = Arrays.asList(
            "bio", "location", "profile_photo_url", "cover_photo_url", "interests", "skills", "tags"
    );

    @Transactional
    public ProfileResponse createProfile(CreateProfileRequest request) {
        if (profileRepository.existsByUserId(request.getUserId())) {
            throw new ProfileException("Profile already exists for this user", "PROFILE_EXISTS");
        }

        if (profileRepository.existsByHandleIgnoreCase(request.getHandle())) {
            throw new ProfileException("Handle already taken", "HANDLE_TAKEN");
        }

        Profile profile = Profile.builder()
                .userId(request.getUserId())
                .handle(request.getHandle())
                .name(request.getName())
                .bio(request.getBio())
                .location(request.getLocation())
                .profilePhotoUrl(request.getProfilePhotoUrl())
                .coverPhotoUrl(request.getCoverPhotoUrl())
                .build();

        Profile savedProfile = profileRepository.save(profile);

        for (String field : DEFAULT_FIELDS) {
            ProfileSetting setting = ProfileSetting.builder()
                    .profile(savedProfile)
                    .fieldName(field)
                    .visibility(VisibilityLevel.PUBLIC)
                    .build();
            settingRepository.save(setting);
        }

        log.info("Created profile for user: {}", request.getUserId());
        return ProfileResponse.fromEntity(savedProfile);
    }

    public ProfileResponse getProfileById(UUID profileId) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileException("Profile not found", "PROFILE_NOT_FOUND"));
        return ProfileResponse.fromEntity(profile);
    }

    public ProfileResponse getProfileByUserId(UUID userId) {
        Profile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new ProfileException("Profile not found", "PROFILE_NOT_FOUND"));
        return ProfileResponse.fromEntity(profile);
    }

    public ProfileResponse getProfileByHandle(String handle) {
        Profile profile = profileRepository.findByHandleIgnoreCase(handle)
                .orElseThrow(() -> new ProfileException("Profile not found", "PROFILE_NOT_FOUND"));
        return ProfileResponse.fromEntity(profile);
    }

    @Transactional
    public ProfileResponse updateProfile(UUID profileId, UpdateProfileRequest request) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileException("Profile not found", "PROFILE_NOT_FOUND"));

        if (request.getHandle() != null && !request.getHandle().equalsIgnoreCase(profile.getHandle())) {
            if (profileRepository.existsByHandleIgnoreCase(request.getHandle())) {
                throw new ProfileException("Handle already taken", "HANDLE_TAKEN");
            }
            profile.setHandle(request.getHandle());
        }

        if (request.getName() != null) {
            profile.setName(request.getName());
        }
        if (request.getBio() != null) {
            profile.setBio(request.getBio());
        }
        if (request.getLocation() != null) {
            profile.setLocation(request.getLocation());
        }
        if (request.getProfilePhotoUrl() != null) {
            profile.setProfilePhotoUrl(request.getProfilePhotoUrl());
        }
        if (request.getCoverPhotoUrl() != null) {
            profile.setCoverPhotoUrl(request.getCoverPhotoUrl());
        }

        Profile updatedProfile = profileRepository.save(profile);
        log.info("Updated profile: {}", profileId);
        return ProfileResponse.fromEntity(updatedProfile);
    }

    @Transactional
    public void deleteProfile(UUID profileId) {
        if (!profileRepository.existsById(profileId)) {
            throw new ProfileException("Profile not found", "PROFILE_NOT_FOUND");
        }
        profileRepository.deleteById(profileId);
        log.info("Deleted profile: {}", profileId);
    }

    public ProfileListResponse searchProfiles(String query, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Profile> profiles = profileRepository.searchByNameOrHandle(query, pageable);
        
        return ProfileListResponse.builder()
                .profiles(profiles.getContent().stream()
                        .map(ProfileResponse::fromEntity)
                        .collect(Collectors.toList()))
                .total(profiles.getTotalElements())
                .page(page)
                .size(size)
                .build();
    }

    public ProfileListResponse findByInterest(String interest, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Profile> profiles = profileRepository.findByInterest(interest, pageable);
        
        return ProfileListResponse.builder()
                .profiles(profiles.getContent().stream()
                        .map(ProfileResponse::fromEntity)
                        .collect(Collectors.toList()))
                .total(profiles.getTotalElements())
                .page(page)
                .size(size)
                .build();
    }

    public ProfileListResponse findBySkill(String skill, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Profile> profiles = profileRepository.findBySkill(skill, pageable);
        
        return ProfileListResponse.builder()
                .profiles(profiles.getContent().stream()
                        .map(ProfileResponse::fromEntity)
                        .collect(Collectors.toList()))
                .total(profiles.getTotalElements())
                .page(page)
                .size(size)
                .build();
    }

    public List<ProfileSettingResponse> getSettings(UUID profileId) {
        if (!profileRepository.existsById(profileId)) {
            throw new ProfileException("Profile not found", "PROFILE_NOT_FOUND");
        }
        return settingRepository.findByProfileId(profileId).stream()
                .map(ProfileSettingResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<ProfileSettingResponse> updateSettings(UUID profileId, BulkUpdateSettingsRequest request) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileException("Profile not found", "PROFILE_NOT_FOUND"));

        for (UpdateSettingRequest settingRequest : request.getSettings()) {
            ProfileSetting setting = settingRepository
                    .findByProfileIdAndFieldName(profileId, settingRequest.getFieldName())
                    .orElse(ProfileSetting.builder()
                            .profile(profile)
                            .fieldName(settingRequest.getFieldName())
                            .build());

            setting.setVisibility(settingRequest.getVisibility());
            if (settingRequest.getAllowedLayers() != null) {
                setting.setAllowedLayers(String.join(",", settingRequest.getAllowedLayers()));
            } else {
                setting.setAllowedLayers(null);
            }
            settingRepository.save(setting);
        }

        return getSettings(profileId);
    }

    @Transactional
    public ProfileSettingResponse updateSetting(UUID profileId, String fieldName, UpdateSettingRequest request) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileException("Profile not found", "PROFILE_NOT_FOUND"));

        ProfileSetting setting = settingRepository
                .findByProfileIdAndFieldName(profileId, fieldName)
                .orElse(ProfileSetting.builder()
                        .profile(profile)
                        .fieldName(fieldName)
                        .build());

        setting.setVisibility(request.getVisibility());
        if (request.getAllowedLayers() != null) {
            setting.setAllowedLayers(String.join(",", request.getAllowedLayers()));
        } else {
            setting.setAllowedLayers(null);
        }

        ProfileSetting savedSetting = settingRepository.save(setting);
        return ProfileSettingResponse.fromEntity(savedSetting);
    }

    public List<InterestResponse> getInterests(UUID profileId, InterestType type) {
        if (!profileRepository.existsById(profileId)) {
            throw new ProfileException("Profile not found", "PROFILE_NOT_FOUND");
        }
        return interestRepository.findByProfileIdAndInterestType(profileId, type).stream()
                .map(InterestResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public InterestResponse addInterest(UUID profileId, InterestType type, CreateInterestRequest request) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileException("Profile not found", "PROFILE_NOT_FOUND"));

        ProfileInterest interest = ProfileInterest.builder()
                .profile(profile)
                .interestType(type)
                .name(request.getName())
                .category(request.getCategory())
                .build();

        ProfileInterest savedInterest = interestRepository.save(interest);
        log.info("Added {} to profile {}: {}", type, profileId, request.getName());
        return InterestResponse.fromEntity(savedInterest);
    }

    @Transactional
    public void removeInterest(UUID profileId, UUID interestId) {
        if (!profileRepository.existsById(profileId)) {
            throw new ProfileException("Profile not found", "PROFILE_NOT_FOUND");
        }
        if (!interestRepository.existsById(interestId)) {
            throw new ProfileException("Interest not found", "INTEREST_NOT_FOUND");
        }
        interestRepository.deleteById(interestId);
        log.info("Removed interest {} from profile {}", interestId, profileId);
    }
}
