package com.smart_access.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class AttendanceGroupDTOwithPagination {

    private List<AttendanceGroupDTOwithTimesheetAndUserCount> groups;
    @JsonProperty("items_per_page")
    private Integer itemsPerPage;
    @JsonProperty("current_page")
    private Integer currentPage;
    @JsonProperty("total_pages")
    private Integer totalPages;

    public AttendanceGroupDTOwithPagination() {
    }

    public AttendanceGroupDTOwithPagination(List<AttendanceGroupDTOwithTimesheetAndUserCount> groups, Integer itemsPerPage, Integer currentPage, Integer totalPages) {
        this.groups = groups;
        this.itemsPerPage = itemsPerPage;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public List<AttendanceGroupDTOwithTimesheetAndUserCount> getGroups() {
        return groups;
    }

    public void setGroups(List<AttendanceGroupDTOwithTimesheetAndUserCount> groups) {
        this.groups = groups;
    }

    public Integer getItemsPerPage() {
        return itemsPerPage;
    }

    public void setItemsPerPage(Integer itemsPerPage) {
        this.itemsPerPage = itemsPerPage;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }
}
