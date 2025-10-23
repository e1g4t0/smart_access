package com.smart_access.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class UserDTOwithGroupAndPagination {

    private List<UserDTOwithGroup> users;
    @JsonProperty("items_per_page")
    private Integer itemsPerPage;
    @JsonProperty("current_page")
    private Integer currentPage;
    @JsonProperty("total_pages")
    private Integer totalPages;

    public UserDTOwithGroupAndPagination() {
    }

    public UserDTOwithGroupAndPagination(List<UserDTOwithGroup> users, Integer itemsPerPage, Integer currentPage, Integer totalPages) {
        this.users = users;
        this.itemsPerPage = itemsPerPage;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
    }

    public List<UserDTOwithGroup> getUsers() {
        return users;
    }

    public void setUsers(List<UserDTOwithGroup> users) {
        this.users = users;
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
