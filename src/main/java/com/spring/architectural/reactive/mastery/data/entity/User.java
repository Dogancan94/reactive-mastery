package com.spring.architectural.reactive.mastery.data.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import java.util.UUID;

@Getter
@Setter
@Table(name = "users")
public class User {

    @Id
    private UUID id;

    @NotNull(message = "Firstname can not be empty")
    @Column("first_name")
    private String firstName;

    @NotNull(message = "Lastname can not be null.")
    @Column("last_name")
    private String lastName;

    @NotNull(message = "Email can not be null")
    @Email(message = "Please enter a valid email")
    @Column("email")
    private String email;

    @NotNull(message = "Password can not be empty")
    @Column("password")
    private String password;
}
