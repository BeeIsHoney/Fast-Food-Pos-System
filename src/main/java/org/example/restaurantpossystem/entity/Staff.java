package org.example.restaurantpossystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    @Column(unique = true,nullable = false)
    private String userName;
    @NotBlank
    @Column(nullable = false)
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(nullable = false)
    private Role role;

    public Staff(String userName, Role role, String passwordHash) {
        this.userName = userName;
        this.role = role;
        this.passwordHash = passwordHash;
    }
}
