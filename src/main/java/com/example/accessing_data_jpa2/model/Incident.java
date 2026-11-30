package com.example.accessing_data_jpa2.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "incidents")
@Data
@NoArgsConstructor

public class Incident {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titol;

    @Column()
    private String descripcio;

    @Column(name = "data_obertura", nullable = false)
    private LocalDateTime dataObertura = LocalDateTime.now();

    @Column(nullable = false)
    private String estat; //OBERT, TANCAT, EN_PROCES

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id") //clau forana FK
    private Customer customer;
}