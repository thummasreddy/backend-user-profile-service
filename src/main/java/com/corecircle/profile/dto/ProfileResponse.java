package com.corecircle.profile.dto;

import com.corecircle.profile.entity.Profile;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileResponse {

    private UUID id;
    private UUID userId;
    private String handle;
    private String name;
    private String bio;
    private String location;
    private String profilePhotoUrl;
    private String coverPhotoUrl;
    private Instant createdAt;
    private Instant updatedAt;

    public static ProfileResponse fromEntity(Profile profile) {
        return ProfileResponse.builder()
                .id(profile.getId())
                .userId(profile.getUserId())
                .handle(profile.getHandle())
                .name(profile.getName())
                .bio(profile.getBio())
                .location(profile.getLocation())
                .profilePhotoUrl(profile.getProfilePhotoUrl())
                .coverPhotoUrl(profile.getCoverPhotoUrl())
                .createdAt(profile.getCreatedAt())
                .updatedAt(profile.getUpdatedAt())
                .build();
    }
}
