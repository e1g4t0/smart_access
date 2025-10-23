package com.smart_access.controller;

import com.smart_access.dto.TourniquetTypeDTO;
import com.smart_access.service.TourniquetTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/type")
public class TourniquetTypeController {

    @Autowired
    private TourniquetTypeService tourniquetTypeService;

    @GetMapping
    public ResponseEntity<List<TourniquetTypeDTO>> getAllTourniquetTypes(){

        List<TourniquetTypeDTO> tourniquetTypeDTOList = tourniquetTypeService.getAllTourniquetTypes();

        return new ResponseEntity<>(tourniquetTypeDTOList, HttpStatus.OK);
    }
}
