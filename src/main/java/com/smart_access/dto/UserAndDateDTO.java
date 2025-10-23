package com.smart_access.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class UserAndDateDTO {

    @JsonProperty("id")
    private Long id;
    @JsonProperty("title")
    private String fullName;
    @JsonProperty("start")
    private LocalDateTime arrivalDate;

    public UserAndDateDTO() {
    }

    public UserAndDateDTO(Long id, String fullName, LocalDateTime arrivalDate) {
        this.id = id;
        this.fullName = fullName;
        this.arrivalDate = arrivalDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDateTime getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(LocalDateTime arrivalDate) {
        this.arrivalDate = arrivalDate;
    }
}
