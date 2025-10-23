package com.smart_access.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tourniquet_tag")
public class TourniquetTagEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tourniquet_tag_id")
    private Long id;
    @Column(name = "tourniquet_tag_tittle")
    private String tagTittle;
    @OneToMany(mappedBy = "tourniquetTag")
    private List<TourniquetEntity> tourniquets = new ArrayList<>();
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "organization_id")
    private OrganizationEntity organization;

    public TourniquetTagEntity() {
    }

    public TourniquetTagEntity(String tagTittle) {
        this.tagTittle = tagTittle;
    }

    public TourniquetTagEntity(String tagTittle, OrganizationEntity organization) {
        this.tagTittle = tagTittle;
        this.organization = organization;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTagTittle() {
        return tagTittle;
    }

    public void setTagTittle(String tagTittle) {
        this.tagTittle = tagTittle;
    }

    public List<TourniquetEntity> getTourniquets() {
        return tourniquets;
    }

    public void setTourniquets(List<TourniquetEntity> tourniquets) {
        this.tourniquets = tourniquets;
    }

    public OrganizationEntity getOrganization() {
        return organization;
    }

    public void setOrganization(OrganizationEntity organization) {
        this.organization = organization;
    }
}
