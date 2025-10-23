package com.smart_access.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tourniquet")
public class TourniquetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tourniquet_id")
    private Long id;
    @Column(name = "tourniquet_tittle")
    private String tittle;
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "tourniquet_status_id")
//    private TourniquetStatusEntity tourniquetStatus;
    @Column(name = "request_date")
    private LocalDateTime requestDate;
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "tourniquet_tag_id")
    private TourniquetTagEntity tourniquetTag;
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "tourniquet_type_id")
    private TourniquetTypeEntity tourniquetType;
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "organization_id")
    private OrganizationEntity organization;

    public TourniquetEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

//    public TourniquetStatusEntity getTourniquetStatus() {
//        return tourniquetStatus;
//    }
//
//    public void setTourniquetStatus(TourniquetStatusEntity tourniquetStatus) {
//        this.tourniquetStatus = tourniquetStatus;
//    }

    public TourniquetTagEntity getTourniquetTag() {
        return tourniquetTag;
    }

    public void setTourniquetTag(TourniquetTagEntity tourniquetTag) {
        this.tourniquetTag = tourniquetTag;
    }

    public TourniquetTypeEntity getTourniquetType() {
        return tourniquetType;
    }

    public void setTourniquetType(TourniquetTypeEntity tourniquetType) {
        this.tourniquetType = tourniquetType;
    }

    public OrganizationEntity getOrganization() {
        return organization;
    }

    public void setOrganization(OrganizationEntity organization) {
        this.organization = organization;
    }

    public LocalDateTime getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDateTime requestDate) {
        this.requestDate = requestDate;
    }
}
