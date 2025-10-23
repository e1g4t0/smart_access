package com.smart_access.controller;

import com.smart_access.dto.AttendanceGroupDTOWithSchedule;
import com.smart_access.dto.AttendanceGroupDTOwithPagination;
import com.smart_access.dto.UserAndDateDTO;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.security.credentials.UserDetailsImpl;
import com.smart_access.service.AttendanceGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping(value = "/attendance-group")
public class AttendanceGroupController {

    @Autowired
    private AttendanceGroupService attendanceGroupService;

    @GetMapping
    public ResponseEntity<AttendanceGroupDTOwithPagination> getAtendanceGroupPaginated(@RequestParam(name = "search_query", required = false) String searchQuery,
                                                                                       @RequestParam(name = "current_page") Integer currentPage,
                                                                                       @RequestParam(name = "items_per_page") Integer itemsPerPage){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        AttendanceGroupDTOwithPagination attendanceGroupDTOwithPagination = attendanceGroupService.getAttendanceGroupsPaginated(organization,
                searchQuery,
                currentPage,
                itemsPerPage);

        return new ResponseEntity<>(attendanceGroupDTOwithPagination, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity createAttendanceGroup(@RequestParam(name = "title") String title,
                                                @RequestParam(name = "onMonday") Boolean onMonday,
                                                @RequestParam(name = "onTuesday") Boolean onTuesday,
                                                @RequestParam(name = "onWednesday") Boolean onWednesday,
                                                @RequestParam(name = "onThursday") Boolean onThursday,
                                                @RequestParam(name = "onFriday") Boolean onFriday,
                                                @RequestParam(name = "onSaturday") Boolean onSaturday,
                                                @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) @RequestParam(name = "startTime") LocalTime startTime,
                                                @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) @RequestParam(name = "endTime") LocalTime endTime){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = userDetails.getUser().getAttendanceGroup().getOrganization();

        attendanceGroupService.createAttendanceGroup(title, onMonday, onTuesday, onWednesday, onThursday, onFriday, onSaturday, startTime, endTime, organization);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<UserAndDateDTO>> getAttendanceUserCurrentMonth(@PathVariable("id") Long attendanceGroupId,
                                                                              @RequestParam(name = "isOwner", required = false, defaultValue = "false") Boolean isOwner){

        LocalDateTime currentDate = LocalDateTime.now();

        String yearAsString = String.valueOf(currentDate.getYear());
        int monthValue = currentDate.getMonthValue();
        String formattedMonthAsString = (monthValue < 10 ? "0" + monthValue : "" + monthValue);
        String datePattern = yearAsString + "-" + formattedMonthAsString;

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = null;

        if (isOwner){
            organization = userDetails.getUser().getAttendanceGroup().getOrganization();
        }

        List<UserAndDateDTO> userAndDateDTOList = attendanceGroupService.getAttendanceUserByDatePattern(attendanceGroupId, datePattern, organization);

        return new ResponseEntity<>(userAndDateDTOList, HttpStatus.OK);
    }

    @GetMapping("/schedule/{id}")
    public ResponseEntity<AttendanceGroupDTOWithSchedule> getAttendanceGroupWithSchedule(@PathVariable("id") Long attendanceGroupId){

        return ResponseEntity.ok(attendanceGroupService.getAttendanceGroup(attendanceGroupId));
    }

    @GetMapping("/{id}/{date_pattern}")
    public ResponseEntity<List<UserAndDateDTO>> getAttendanceUserByDate(@PathVariable("id") Long attendanceGroupId,
                                                                        @PathVariable("date_pattern") String datePattern,
                                                                        @RequestParam(name = "isOwner", required = false, defaultValue = "false") Boolean isOwner){

        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        OrganizationEntity organization = null;

        if (isOwner){
            organization = userDetails.getUser().getAttendanceGroup().getOrganization();
        }


        List<UserAndDateDTO> userAndDateDTOList = attendanceGroupService.getAttendanceUserByDatePattern(attendanceGroupId, datePattern, organization);

        return new ResponseEntity<>(userAndDateDTOList, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateAttendanceGroup(@PathVariable(name = "id") Long attendanceGroupId,
                                                      @RequestParam(name = "title", required = false) String title,
                                                      @RequestParam(name = "onMonday", required = false) Boolean onMonday,
                                                      @RequestParam(name = "onTuesday", required = false) Boolean onTuesday,
                                                      @RequestParam(name = "onWednesday", required = false) Boolean onWednesday,
                                                      @RequestParam(name = "onThursday", required = false) Boolean onThursday,
                                                      @RequestParam(name = "onFriday", required = false) Boolean onFriday,
                                                      @RequestParam(name = "onSaturday", required = false) Boolean onSaturday,
                                                      @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) @RequestParam(name = "startTime", required = false) LocalTime startTime,
                                                      @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) @RequestParam(name = "endTime", required = false) LocalTime endTime){

        attendanceGroupService.updateAttendanceGroup(attendanceGroupId, title, onMonday, onTuesday, onWednesday,
                onThursday, onFriday, onSaturday, startTime, endTime);

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> putUserIntoAttendanceGroup(@PathVariable(name = "id") Long attendanceGroupId,
                                                           @RequestParam(name = "user_id") Long userId){

        attendanceGroupService.putUserIntoAttendanceGroup(attendanceGroupId, userId);

        return ResponseEntity.ok().build();
    }
}
