package com.corecircle.profile.dto;

import com.corecircle.profile.entity.VisibilityLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateSettingRequest {

    @NotBlank(message = "Field name is required")
    private String fieldName;

    @NotNull(message = "Visibility is required")
    private VisibilityLevel visibility;

    private List<String> allowedLayers;
}
