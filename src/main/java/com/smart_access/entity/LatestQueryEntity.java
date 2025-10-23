package com.smart_access.entity;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "latest_query")
public class LatestQueryEntity {

    @Id
    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "latest_query")
    private LocalDateTime latestQueryDate;

    public LatestQueryEntity() {
    }

    public LatestQueryEntity(Long organizationId, LocalDateTime latestQueryDate) {
        this.organizationId = organizationId;
        this.latestQueryDate = latestQueryDate;
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(Long organizationId) {
        this.organizationId = organizationId;
    }

    public LocalDateTime getLatestQueryDate() {
        return latestQueryDate;
    }

    public void setLatestQueryDate(LocalDateTime latestQueryDate) {
        this.latestQueryDate = latestQueryDate;
    }
}
