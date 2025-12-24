package com.corecircle.profile.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BulkUpdateSettingsRequest {

    @NotEmpty(message = "Settings list cannot be empty")
    @Valid
    private List<UpdateSettingRequest> settings;
}
