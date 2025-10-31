package com.Lidigu.Auth0.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {
    private String emailId;
    private String password;
}

