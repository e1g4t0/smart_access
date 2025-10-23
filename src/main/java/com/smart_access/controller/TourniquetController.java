package com.smart_access.controller;

import com.smart_access.dto.TourniquetDTO;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.security.credentials.UserDetailsImpl;
import com.smart_access.service.TourniquetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tourniquet")
public class TourniquetController {

    @Autowired
    private TourniquetService tourniquetService;

//    @GetMapping
//    public ResponseEntity<List<TourniquetDTO>> getTourniquetsByTourniquetTag(@RequestParam(name = "search_query", required = false) String searchQuery,
//                                                                             @RequestParam(name = "tag_id") Long tagId){
//
//        List<TourniquetDTO> tourniquetDTOList = tourniquetService.getTourniquetByTagId(searchQuery, tagId);
//
//        return new ResponseEntity<>(tourniquetDTOList, HttpStatus.OK);
//    }
//

    @PostMapping
    public ResponseEntity<Void> postTouriquet(@RequestParam(name = "title") String tourniquetTitle,
                                              @RequestParam(name = "tag_id") Long touriquetTagId,
                                              @RequestParam(name = "type_id") Long touriquetTypeId){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        tourniquetService.createTouriquet(tourniquetTitle, touriquetTagId, touriquetTypeId, organization);

        return ResponseEntity.ok().build();
    }
    @GetMapping
    public ResponseEntity<List<TourniquetDTO>> getTourniquetsByOrganization(){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        return ResponseEntity.ok(tourniquetService.getTourniquetByOrganization(organization));
    }
}
