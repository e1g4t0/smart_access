package com.smart_access.controller;

import com.smart_access.dto.TagDTO;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.security.credentials.UserDetailsImpl;
import com.smart_access.service.TourniquetTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tag")
public class TourniquetTagController {

    @Autowired
    private TourniquetTagService tourniquetTagService;
    @GetMapping
    public ResponseEntity<List<TagDTO>> getAllTags(){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        List<TagDTO> tagDTOList = tourniquetTagService.findAllTagsInOrganization(organization);
        return new ResponseEntity<>(tagDTOList, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity createTag(@RequestParam(name = "tittle") String tagTittle){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        tourniquetTagService.createTag(tagTittle, organization);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping
    public ResponseEntity updateTag(@RequestParam(name = "tag_id") Long tagId,
                                    @RequestParam(name = "tittle") String tagTittle){

        tourniquetTagService.updateTag(tagId, tagTittle);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping
    public ResponseEntity deleteTag(@RequestParam(name = "tag_id") Long tagId){

        tourniquetTagService.deleteTag(tagId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
