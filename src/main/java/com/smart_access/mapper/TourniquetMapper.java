package com.smart_access.mapper;

import com.smart_access.dto.TagDTO;
import com.smart_access.dto.TourniquetDTO;
import com.smart_access.dto.TourniquetTypeDTO;
import com.smart_access.entity.TourniquetEntity;
import com.smart_access.entity.TourniquetTagEntity;
import com.smart_access.entity.TourniquetTypeEntity;
import io.swagger.v3.oas.models.links.Link;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TourniquetMapper {

    public static TourniquetDTO getTourniquetDTOFromTourniquetEntity(TourniquetEntity tourniquet, String status, LocalDateTime updateDate){

        String type = tourniquet.getTourniquetType().getTypeTittle();
        TagDTO tagDTO = getTagDTOFromTourniquetTagEntity(tourniquet.getTourniquetTag());
        return new TourniquetDTO(tourniquet.getId(), tourniquet.getTittle(), status, type, tagDTO, updateDate.plusHours(5), tourniquet.getRequestDate());
    }

    public static TagDTO getTagDTOFromTourniquetTagEntity(TourniquetTagEntity tourniquetTag){
        return new TagDTO(tourniquetTag.getId(),
                tourniquetTag.getTagTittle());
    }

    public static TourniquetTypeDTO getTourniquetTypeDTOFromTourniquetTypeEntity(TourniquetTypeEntity tourniquetType){
        return new TourniquetTypeDTO(tourniquetType.getId(),
                tourniquetType.getTypeTittle());
    }

    public static List<TourniquetDTO> getTourniquetDTOSFromTourniquetEntities(List<TourniquetEntity> tourniquets, String status, LocalDateTime updateDate){

        List<TourniquetDTO> tourniquetDTOS = new ArrayList<>();
        for (TourniquetEntity tourniquet:
             tourniquets) {

            tourniquetDTOS.add(getTourniquetDTOFromTourniquetEntity(tourniquet, status, updateDate));
        }

        return tourniquetDTOS;
    }
}
