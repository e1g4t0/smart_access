package com.smart_access.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tourniquet_type")
public class TourniquetTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tourniquet_type_id")
    private Long id;
    @Column(name = "tourniquet_type_tittle")
    private String typeTittle;
    @OneToMany(mappedBy = "tourniquetType")
    List<TourniquetEntity> tourniquets = new ArrayList<>();

    public TourniquetTypeEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTypeTittle() {
        return typeTittle;
    }

    public void setTypeTittle(String typeTittle) {
        this.typeTittle = typeTittle;
    }

    public List<TourniquetEntity> getTourniquets() {
        return tourniquets;
    }

    public void setTourniquets(List<TourniquetEntity> tourniquets) {
        this.tourniquets = tourniquets;
    }
}
