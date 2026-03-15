package com.jsp.TravelNest.dto.user;

import lombok.*;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class AuthResponse {
    private String email;
    private String password;
}
