package com.stock.portfolio.tracker.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserRequestDto {
    private String fullName;
    private String mobileNumber;
    private String email;
    private String password;
    private String role;
}
