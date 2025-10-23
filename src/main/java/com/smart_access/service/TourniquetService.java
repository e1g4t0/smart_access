package com.smart_access.service;

import com.smart_access.dto.TourniquetDTO;
import com.smart_access.entity.*;
import com.smart_access.mapper.TourniquetMapper;
import com.smart_access.repository.LatestQueryRepository;
import com.smart_access.repository.TourniquetRepository;
import com.smart_access.repository.TourniquetTagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TourniquetService {

    @Autowired
    private TourniquetRepository tourniquetRepository;

    @Autowired
    private LatestQueryRepository latestQueryRepository;

//    public List<TourniquetDTO> getTourniquetByTagId(String searchQuery, Long tourniquetTagId){
//
//        List<TourniquetDTO> tourniquetDTOList = new ArrayList<>();
//
//        List<TourniquetEntity> tourniquetEntityList = tourniquetRepository.findByTourniquetTagId(tourniquetTagId);
//
//        for (TourniquetEntity tourniquetEntity :
//                tourniquetEntityList) {
//            TourniquetDTO tourniquetDTO = TourniquetMapper.getTourniquetDTOFromTourniquetEntity(tourniquetEntity);
//            tourniquetDTOList.add(tourniquetDTO);
//        }
//
//        return tourniquetDTOList;
//    }

    public List<TourniquetDTO> getTourniquetByOrganization(OrganizationEntity organization) {

        List<TourniquetEntity> tourniquetEntities = tourniquetRepository.findByOrganization(organization);

        LatestQueryEntity latestQueryEntity = latestQueryRepository.findById(organization.getId()).get();

        String status;

        if (latestQueryEntity.getLatestQueryDate().plusSeconds(30).isAfter(LocalDateTime.now())){
            status = "Online";
        } else {
            status = "Offline";
        }

        return TourniquetMapper.getTourniquetDTOSFromTourniquetEntities(tourniquetEntities, status, latestQueryEntity.getLatestQueryDate());
    }

    public TourniquetEntity createTouriquet(String tourniquetTitle, Long touriquetTagId, Long touriquetTypeId, OrganizationEntity organization) {

        TourniquetEntity tourniquet = new TourniquetEntity();

        tourniquet.setTittle(tourniquetTitle);

        TourniquetTagEntity tourniquetTag = new TourniquetTagEntity();
        tourniquetTag.setId(touriquetTagId);

        TourniquetTypeEntity tourniquetType = new TourniquetTypeEntity();
        tourniquetType.setId(touriquetTypeId);

        tourniquet.setTourniquetTag(tourniquetTag);
        tourniquet.setTourniquetType(tourniquetType);
        tourniquet.setRequestDate(LocalDateTime.now());
        tourniquet.setOrganization(organization);
        return tourniquetRepository.save(tourniquet);
    }
}
