package com.svalero.bucketlist.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "user")
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @NotNull(message = "The username cannot be null")
    @NotBlank(message = "The username cannot be empty")
    private String username;
    @Column
    @NotNull(message = "The password cannot be null")
    @NotBlank(message = "The password cannot be empty")
    private String password;
    @Column
    @Email(message = "Email doesn't exists")
    private String email;
    @Column
    private String fullName;
    @Column
    private Boolean active = true;
}
