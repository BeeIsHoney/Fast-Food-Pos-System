package org.example.restaurantpossystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.awt.*;
import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class MenuItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String name;
    @NotNull
    @Min(1)
    private BigDecimal price;
    @ManyToOne
    private MenuCategory category;
    private Boolean isAvailable = true;

    public MenuItems(String name, BigDecimal price, MenuCategory menuCategory) {
        this.name = name;
        this.price = price;
        this.category = menuCategory;

    }
}
