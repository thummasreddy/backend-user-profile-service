package com.corecircle.profile.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileListResponse {

    private List<ProfileResponse> profiles;
    private long total;
    private int page;
    private int size;
}
