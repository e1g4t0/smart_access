package com.smart_access.entity;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "schedule")
public class ScheduleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long id;
    @Column(name = "is_monday")
    private Boolean isMonday;
    @Column(name = "is_tuesday")
    private Boolean isTuesday;
    @Column(name = "is_wednesday")
    private Boolean isWednesday;
    @Column(name = "is_thursday")
    private Boolean isThursday;
    @Column(name = "is_friday")
    private Boolean isFriday;
    @Column(name = "is_saturday")
    private Boolean isSaturday;
    @Column(name = "start_time")
    private LocalTime startTime;
    @Column(name = "end_time")
    private LocalTime endTime;

    public ScheduleEntity() {
    }

    public ScheduleEntity(Boolean isMonday, Boolean isTuesday, Boolean isWednesday, Boolean isThursday, Boolean isFriday, Boolean isSaturday, LocalTime startTime, LocalTime endTime) {
        this.isMonday = isMonday;
        this.isTuesday = isTuesday;
        this.isWednesday = isWednesday;
        this.isThursday = isThursday;
        this.isFriday = isFriday;
        this.isSaturday = isSaturday;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getMonday() {
        return isMonday;
    }

    public void setMonday(Boolean monday) {
        isMonday = monday;
    }

    public Boolean getTuesday() {
        return isTuesday;
    }

    public void setTuesday(Boolean tuesday) {
        isTuesday = tuesday;
    }

    public Boolean getWednesday() {
        return isWednesday;
    }

    public void setWednesday(Boolean wednesday) {
        isWednesday = wednesday;
    }

    public Boolean getThursday() {
        return isThursday;
    }

    public void setThursday(Boolean thursday) {
        isThursday = thursday;
    }

    public Boolean getFriday() {
        return isFriday;
    }

    public void setFriday(Boolean friday) {
        isFriday = friday;
    }

    public Boolean getSaturday() {
        return isSaturday;
    }

    public void setSaturday(Boolean saturday) {
        isSaturday = saturday;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}
