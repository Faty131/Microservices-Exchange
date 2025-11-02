package com.commerce.msachat.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Achat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String currency;

    @ElementCollection
    private List<Long> productsId = new ArrayList<>();

    private double total;

    @Column(name = "date")
    private LocalDateTime date = LocalDateTime.now(); // initialisation automatique
}
