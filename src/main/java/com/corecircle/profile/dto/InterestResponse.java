package com.corecircle.profile.dto;

import com.corecircle.profile.entity.InterestType;
import com.corecircle.profile.entity.ProfileInterest;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterestResponse {

    private UUID id;
    private UUID profileId;
    private InterestType interestType;
    private String name;
    private String category;
    private Instant createdAt;

    public static InterestResponse fromEntity(ProfileInterest interest) {
        return InterestResponse.builder()
                .id(interest.getId())
                .profileId(interest.getProfile().getId())
                .interestType(interest.getInterestType())
                .name(interest.getName())
                .category(interest.getCategory())
                .createdAt(interest.getCreatedAt())
                .build();
    }
}
