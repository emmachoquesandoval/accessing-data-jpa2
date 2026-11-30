package com.example.accessing_data_jpa2.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", nullable = false, length = 100) // Columna no nul·la
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100) // Columna no nul·la
    private String lastName;

    @Column(unique = true)
    private String email;

    @OneToMany(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Incident> incidents = new ArrayList<>();
}