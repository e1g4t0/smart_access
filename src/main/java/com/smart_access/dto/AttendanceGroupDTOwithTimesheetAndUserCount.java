package com.smart_access.dto;

public class AttendanceGroupDTOwithTimesheetAndUserCount {

    private Long id;
    private String tittle;
    private String timesheet;
    private int count;

    public AttendanceGroupDTOwithTimesheetAndUserCount() {
    }

    public AttendanceGroupDTOwithTimesheetAndUserCount(Long id, String tittle, String timesheet, int count) {
        this.id = id;
        this.tittle = tittle;
        this.timesheet = timesheet;
        this.count = count;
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

    public String getTimesheet() {
        return timesheet;
    }

    public void setTimesheet(String timesheet) {
        this.timesheet = timesheet;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
