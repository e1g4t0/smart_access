package com.smart_access.service;

import com.smart_access.dto.TourniquetTypeDTO;
import com.smart_access.entity.TourniquetTypeEntity;
import com.smart_access.mapper.TourniquetMapper;
import com.smart_access.repository.TourniquetTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TourniquetTypeService {

    @Autowired
    private TourniquetTypeRepository tourniquetTypeRepository;

    public List<TourniquetTypeDTO> getAllTourniquetTypes() {

        List<TourniquetTypeEntity> tourniquetTypeEntityList = tourniquetTypeRepository.findAll();
        return tourniquetTypeEntityList.stream().map(TourniquetMapper::getTourniquetTypeDTOFromTourniquetTypeEntity).toList();
    }
}
