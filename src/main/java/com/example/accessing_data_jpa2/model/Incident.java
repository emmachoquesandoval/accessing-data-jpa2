package com.example.accessing_data_jpa2.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "incidents")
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

    public Incident() {
    }

    public Incident(String titol, String descripcio, String estat) {
        this.titol = titol;
        this.descripcio = descripcio;
        this.estat = estat;
    }

    public Long getId() {
        return id;
    }

    public String getTitol() {
        return titol;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public LocalDateTime getDataObertura() {
        return dataObertura;
    }

    public String getEstat() {
        return estat;
    }

    public Customer getCustomer() {
        return customer;
    }
}
/*incident resoruce
get incidents
insicdents service

3 clases misma estgructura
cpontroller mappping
autowired
todi igual*/