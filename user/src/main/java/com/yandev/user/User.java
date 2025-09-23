package com.yandev.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@Entity(name = "t_user")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @SequenceGenerator(
            name = "user_id_sequence",
            sequenceName = "user_id_sequence"
    )
    @GeneratedValue(
          strategy = GenerationType.SEQUENCE,
          generator = "user_id_sequence"
    )
    private Long id;
    private String username;
    private String password;
    private String email;
    private LocalDate createdAt;
}
