package com.smart_access.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.smart_access.entity.ScheduleEntity;

import javax.persistence.Column;
import java.time.LocalTime;

public class AttendanceGroupDTOWithSchedule {
    @JsonProperty(value = "id")
    private Long id;
    @JsonProperty(value = "title")
    private String title;
    @JsonProperty(value = "is_monday")
    private Boolean isMonday;
    @JsonProperty(value = "is_tuesday")
    private Boolean isTuesday;
    @JsonProperty(value = "is_wednesday")
    private Boolean isWednesday;
    @JsonProperty(value = "is_thursday")
    private Boolean isThursday;
    @JsonProperty(value = "is_friday")
    private Boolean isFriday;
    @JsonProperty(value = "is_saturday")
    private Boolean isSaturday;
    @JsonProperty(value = "start_time")
    private LocalTime startTime;
    @JsonProperty(value = "end_time")
    private LocalTime endTime;

    public AttendanceGroupDTOWithSchedule(Long id, String title, Boolean isMonday, Boolean isTuesday, Boolean isWednesday, Boolean isThursday, Boolean isFriday, Boolean isSaturday, LocalTime startTime, LocalTime endTime) {
        this.id = id;
        this.title = title;
        this.isMonday = isMonday;
        this.isTuesday = isTuesday;
        this.isWednesday = isWednesday;
        this.isThursday = isThursday;
        this.isFriday = isFriday;
        this.isSaturday = isSaturday;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
