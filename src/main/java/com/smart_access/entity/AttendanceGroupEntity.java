package com.smart_access.entity;

import javax.persistence.*;

@Entity
@Table(name = "attendance_group")
public class AttendanceGroupEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attendance_group_id")
    private Long id;
    @Column(name = "attendance_tittle")
    private String tittle;
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "schedule_id")
    private ScheduleEntity schedule;
    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "organization_id")
    private OrganizationEntity organization;

    public AttendanceGroupEntity() {
    }

    public AttendanceGroupEntity(String tittle, ScheduleEntity schedule, OrganizationEntity organization) {
        this.tittle = tittle;
        this.schedule = schedule;
        this.organization = organization;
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

    public ScheduleEntity getSchedule() {
        return schedule;
    }

    public void setSchedule(ScheduleEntity schedule) {
        this.schedule = schedule;
    }

    public OrganizationEntity getOrganization() {
        return organization;
    }

    public void setOrganization(OrganizationEntity organization) {
        this.organization = organization;
    }
}
