package com.corecircle.profile.dto;

import com.corecircle.profile.entity.ProfileSetting;
import com.corecircle.profile.entity.VisibilityLevel;
import lombok.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileSettingResponse {

    private UUID id;
    private UUID profileId;
    private String fieldName;
    private VisibilityLevel visibility;
    private List<String> allowedLayers;
    private Instant createdAt;
    private Instant updatedAt;

    public static ProfileSettingResponse fromEntity(ProfileSetting setting) {
        List<String> layers = null;
        if (setting.getAllowedLayers() != null && !setting.getAllowedLayers().isEmpty()) {
            layers = Arrays.asList(setting.getAllowedLayers().split(","));
        }
        
        return ProfileSettingResponse.builder()
                .id(setting.getId())
                .profileId(setting.getProfile().getId())
                .fieldName(setting.getFieldName())
                .visibility(setting.getVisibility())
                .allowedLayers(layers)
                .createdAt(setting.getCreatedAt())
                .updatedAt(setting.getUpdatedAt())
                .build();
    }
}
