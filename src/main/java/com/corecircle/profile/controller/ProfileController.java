package com.corecircle.profile.controller;

import com.corecircle.profile.dto.*;
import com.corecircle.profile.entity.InterestType;
import com.corecircle.profile.service.ProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @PostMapping
    public ResponseEntity<ProfileResponse> createProfile(@Valid @RequestBody CreateProfileRequest request) {
        log.info("Creating profile for user: {}", request.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body(profileService.createProfile(request));
    }

    @GetMapping("/search")
    public ResponseEntity<ProfileListResponse> searchProfiles(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(profileService.searchProfiles(q, page, size));
    }

    @GetMapping("/by-interest")
    public ResponseEntity<ProfileListResponse> findByInterest(
            @RequestParam String interest,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(profileService.findByInterest(interest, page, size));
    }

    @GetMapping("/by-skill")
    public ResponseEntity<ProfileListResponse> findBySkill(
            @RequestParam String skill,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(profileService.findBySkill(skill, page, size));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ProfileResponse> getProfileByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(profileService.getProfileByUserId(userId));
    }

    @GetMapping("/handle/{handle}")
    public ResponseEntity<ProfileResponse> getProfileByHandle(@PathVariable String handle) {
        return ResponseEntity.ok(profileService.getProfileByHandle(handle));
    }

    @GetMapping("/{profileId}")
    public ResponseEntity<ProfileResponse> getProfile(@PathVariable UUID profileId) {
        return ResponseEntity.ok(profileService.getProfileById(profileId));
    }

    @PutMapping("/{profileId}")
    public ResponseEntity<ProfileResponse> updateProfile(
            @PathVariable UUID profileId,
            @Valid @RequestBody UpdateProfileRequest request) {
        return ResponseEntity.ok(profileService.updateProfile(profileId, request));
    }

    @DeleteMapping("/{profileId}")
    public ResponseEntity<Void> deleteProfile(@PathVariable UUID profileId) {
        profileService.deleteProfile(profileId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{profileId}/settings")
    public ResponseEntity<List<ProfileSettingResponse>> getSettings(@PathVariable UUID profileId) {
        return ResponseEntity.ok(profileService.getSettings(profileId));
    }

    @PutMapping("/{profileId}/settings")
    public ResponseEntity<List<ProfileSettingResponse>> updateSettings(
            @PathVariable UUID profileId,
            @Valid @RequestBody BulkUpdateSettingsRequest request) {
        return ResponseEntity.ok(profileService.updateSettings(profileId, request));
    }

    @PutMapping("/{profileId}/settings/{fieldName}")
    public ResponseEntity<ProfileSettingResponse> updateSetting(
            @PathVariable UUID profileId,
            @PathVariable String fieldName,
            @Valid @RequestBody UpdateSettingRequest request) {
        return ResponseEntity.ok(profileService.updateSetting(profileId, fieldName, request));
    }

    @GetMapping("/{profileId}/interests")
    public ResponseEntity<List<InterestResponse>> getInterests(@PathVariable UUID profileId) {
        return ResponseEntity.ok(profileService.getInterests(profileId, InterestType.INTEREST));
    }

    @PostMapping("/{profileId}/interests")
    public ResponseEntity<InterestResponse> addInterest(
            @PathVariable UUID profileId,
            @Valid @RequestBody CreateInterestRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profileService.addInterest(profileId, InterestType.INTEREST, request));
    }

    @DeleteMapping("/{profileId}/interests/{interestId}")
    public ResponseEntity<Void> removeInterest(
            @PathVariable UUID profileId,
            @PathVariable UUID interestId) {
        profileService.removeInterest(profileId, interestId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{profileId}/skills")
    public ResponseEntity<List<InterestResponse>> getSkills(@PathVariable UUID profileId) {
        return ResponseEntity.ok(profileService.getInterests(profileId, InterestType.SKILL));
    }

    @PostMapping("/{profileId}/skills")
    public ResponseEntity<InterestResponse> addSkill(
            @PathVariable UUID profileId,
            @Valid @RequestBody CreateInterestRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profileService.addInterest(profileId, InterestType.SKILL, request));
    }

    @DeleteMapping("/{profileId}/skills/{skillId}")
    public ResponseEntity<Void> removeSkill(
            @PathVariable UUID profileId,
            @PathVariable UUID skillId) {
        profileService.removeInterest(profileId, skillId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{profileId}/tags")
    public ResponseEntity<List<InterestResponse>> getTags(@PathVariable UUID profileId) {
        return ResponseEntity.ok(profileService.getInterests(profileId, InterestType.TAG));
    }

    @PostMapping("/{profileId}/tags")
    public ResponseEntity<InterestResponse> addTag(
            @PathVariable UUID profileId,
            @Valid @RequestBody CreateInterestRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profileService.addInterest(profileId, InterestType.TAG, request));
    }

    @DeleteMapping("/{profileId}/tags/{tagId}")
    public ResponseEntity<Void> removeTag(
            @PathVariable UUID profileId,
            @PathVariable UUID tagId) {
        profileService.removeInterest(profileId, tagId);
        return ResponseEntity.noContent().build();
    }
}
