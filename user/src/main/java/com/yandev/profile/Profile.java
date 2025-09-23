package com.yandev.profile;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class Profile {
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String adress;
    private LocalDate dob;
}
