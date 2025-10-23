package com.smart_access.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AttendanceGroupDTO {
    private String colour;
    @JsonProperty("group_tittle")
    private String groupTittle;
    private int count;

    public AttendanceGroupDTO() {
    }

    public AttendanceGroupDTO(String colour, String groupTittle, int count) {
        this.colour = colour;
        this.groupTittle = groupTittle;
        this.count = count;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getGroupTittle() {
        return groupTittle;
    }

    public void setGroupTittle(String groupTittle) {
        this.groupTittle = groupTittle;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
