//package com.smart_access.entity;
//
//import javax.persistence.*;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "tourniquet_status")
//public class TourniquetStatusEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "tourniquet_status_id")
//    private Long id;
//    @Column(name = "tourniquet_status_tittle")
//    private String statusTittle;
//    @OneToMany(mappedBy = "tourniquetStatus")
//    List<TourniquetEntity> tourniquets = new ArrayList<>();
//
//    public TourniquetStatusEntity() {
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getStatusTittle() {
//        return statusTittle;
//    }
//
//    public void setStatusTittle(String statusTittle) {
//        this.statusTittle = statusTittle;
//    }
//
//    public List<TourniquetEntity> getTourniquets() {
//        return tourniquets;
//    }
//
//    public void setTourniquets(List<TourniquetEntity> tourniquets) {
//        this.tourniquets = tourniquets;
//    }
//}
