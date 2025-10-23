package com.smart_access.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TourniquetTypeDTO {

    private Long id;
    @JsonProperty("tittle")
    private String typeTittle;

    public TourniquetTypeDTO() {
    }

    public TourniquetTypeDTO(Long id, String typeTittle) {
        this.id = id;
        this.typeTittle = typeTittle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTypeTittle() {
        return typeTittle;
    }

    public void setTypeTittle(String typeTittle) {
        this.typeTittle = typeTittle;
    }
}
