package com.smart_access.controller;

import com.smart_access.entity.OrganizationEntity;
import com.smart_access.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
@RequestMapping(value = "/organization")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    @PostMapping
    public ResponseEntity<Void> createOrganization(@RequestParam(name = "first_name") String firstName,
                                                   @RequestParam(name = "last_name") String lastName,
                                                   @RequestParam(name = "email") String email,
                                                   @RequestParam(name = "phone_number") String phoneNumber,
                                                   @RequestParam(name = "title") String title,
                                                   @RequestParam(name = "password") String password) throws URISyntaxException {

        organizationService.create(firstName, lastName, email, phoneNumber, title, password);
        return ResponseEntity.created(new URI("")).build();
    }


}
