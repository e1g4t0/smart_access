package com.smart_access.dto;

public class AttendanceGroupBriefDTO {

    private Long id;

    private String tittle;

    public AttendanceGroupBriefDTO() {
    }

    public AttendanceGroupBriefDTO(Long id, String tittle) {
        this.id = id;
        this.tittle = tittle;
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
}
