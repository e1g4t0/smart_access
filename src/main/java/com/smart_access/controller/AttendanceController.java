package com.smart_access.controller;

import com.smart_access.dto.AttendanceGroupDTO;
import com.smart_access.dto.MonthDTO;
import com.smart_access.dto.UserDTOwithGroup;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.UserEntity;
import com.smart_access.security.credentials.UserDetailsImpl;
import com.smart_access.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping(value = "/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping
    public ResponseEntity createAttendanceItem(@RequestParam(name = "user_id") Long userId,
                                               @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) @RequestParam(name = "arrival_time") LocalDateTime arrivalTime){

        attendanceService.save(userId, arrivalTime);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/chart")
    public ResponseEntity<List<MonthDTO>> getChartData(){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        List<MonthDTO> listOfMonthCount = attendanceService.getDataByMonth(organization);

        return new ResponseEntity<>(listOfMonthCount, HttpStatus.OK);
    }

    @GetMapping("/pie-chart")
    public ResponseEntity<List<AttendanceGroupDTO>> getPieChartData(){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();
        List<AttendanceGroupDTO> listOfAttendanceGroupDTO = attendanceService.getAttendanceCountByGroupAsList(organization);

        return new ResponseEntity<>(listOfAttendanceGroupDTO, HttpStatus.OK);
    }

    @GetMapping("/last/{number}")
    public ResponseEntity<List<UserDTOwithGroup>> getLastUsers(@PathVariable("number") Integer numberOfRecords,
                                                               @RequestParam(name = "isOwner", required = false, defaultValue = "false") Boolean isOwner){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        List<UserDTOwithGroup> listOfLastUsers;

        if (isOwner){
            listOfLastUsers = attendanceService.getLastUsers(organization, numberOfRecords);
        } else {
            listOfLastUsers = attendanceService.getLastUsers(userDetails.getUser().getAttendanceGroup(), numberOfRecords);
        }

        return new ResponseEntity<>(listOfLastUsers, HttpStatus.OK);
    }
}
