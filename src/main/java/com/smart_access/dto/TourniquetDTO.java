package com.smart_access.dto;

import java.time.LocalDateTime;

public class TourniquetDTO {

    private Long id;
    private String title;
    private String status;
    private String type;
    private TagDTO tag;
    private LocalDateTime updatedDate;
    private LocalDateTime applicationDate;

    public TourniquetDTO() {
    }

    public TourniquetDTO(Long id, String title, String status, String type, TagDTO tag, LocalDateTime updatedDate, LocalDateTime applicationDate) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.type = type;
        this.tag = tag;
        this.updatedDate = updatedDate;
        this.applicationDate = applicationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public TagDTO getTag() {
        return tag;
    }

    public void setTag(TagDTO tag) {
        this.tag = tag;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDateTime applicationDate) {
        this.applicationDate = applicationDate;
    }
}
