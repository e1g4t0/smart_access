package com.smart_access.service;

import com.smart_access.dto.AttendanceGroupDTOWithSchedule;
import com.smart_access.dto.AttendanceGroupDTOwithPagination;
import com.smart_access.dto.AttendanceGroupDTOwithTimesheetAndUserCount;
import com.smart_access.dto.UserAndDateDTO;
import com.smart_access.entity.*;
import com.smart_access.mapper.AttendanceGroupMapper;
import com.smart_access.mapper.UserMapper;
import com.smart_access.repository.AttendanceGroupRepository;
import com.smart_access.repository.AttendanceItemRepository;
import com.smart_access.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AttendanceGroupService {
    
    @Autowired
    private AttendanceGroupRepository attendanceGroupRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AttendanceItemRepository attendanceItemRepository;

    public AttendanceGroupDTOwithPagination getAttendanceGroupsPaginated(OrganizationEntity organization, String searchQuery, Integer currentPage, Integer itemsPerPage){


        List<AttendanceGroupDTOwithTimesheetAndUserCount> attendanceGroupDTOwithTimesheetAndUserCountList = new ArrayList<>();

        Pageable pageableQuery = PageRequest.of(currentPage, itemsPerPage);

        List<AttendanceGroupEntity> attendanceGroupEntitiesList;
        int totalCountOfAttendanceGroups;
        if (searchQuery == null){

            attendanceGroupEntitiesList = attendanceGroupRepository.findAllByOrganization(pageableQuery, organization);
            totalCountOfAttendanceGroups = attendanceGroupRepository.countAllByOrganization(organization);
        } else {

            attendanceGroupEntitiesList = attendanceGroupRepository.findAllByOrganization(pageableQuery, organization, searchQuery);
            totalCountOfAttendanceGroups = attendanceGroupRepository.countAllByOrganization(organization, searchQuery);
        }

        for (AttendanceGroupEntity attendanceGroup :
                attendanceGroupEntitiesList) {

            String timesheet = getTimesheet(attendanceGroup.getSchedule());
            int userCount = userRepository.getUserCountByGroup(attendanceGroup);
            AttendanceGroupDTOwithTimesheetAndUserCount attendanceGroupDTOwithTimesheetAndUserCount = AttendanceGroupMapper.buldAttendanceGroupDTOwithTimesheetAndUserCount(attendanceGroup,
                    timesheet, userCount);
            attendanceGroupDTOwithTimesheetAndUserCountList.add(attendanceGroupDTOwithTimesheetAndUserCount);
        }

        int totalNumberOfPages = (int) Math.ceil((double) totalCountOfAttendanceGroups / itemsPerPage);

        return new AttendanceGroupDTOwithPagination(attendanceGroupDTOwithTimesheetAndUserCountList, itemsPerPage, currentPage, totalNumberOfPages);
    }

    private String getTimesheet(ScheduleEntity schedule){

        StringBuilder timesheet = new StringBuilder();

        if (schedule.getMonday()){
            timesheet.append("Mon-");
        }

        if (schedule.getTuesday()){
            timesheet.append("Tue-");
        }

        if (schedule.getWednesday()){
            timesheet.append("Wed-");
        }

        if (schedule.getThursday()){
            timesheet.append("Thu-");
        }

        if (schedule.getFriday()){
            timesheet.append("Fri-");
        }

        if (schedule.getSaturday()){
            timesheet.append("Sat-");
        }

        timesheet.deleteCharAt(timesheet.length() - 1);

        timesheet.append(" | ");

        String startDateAsString = schedule.getStartTime().toString();
        String endDateAsString = schedule.getEndTime().toString();

        timesheet.append(startDateAsString);
        timesheet.append("-");
        timesheet.append(endDateAsString);

        return String.valueOf(timesheet);
    }

    public AttendanceGroupEntity createAttendanceGroup(String title, Boolean onMonday, Boolean onTuesday, Boolean onWednesday, Boolean onThursday, Boolean onFriday, Boolean onSaturday, LocalTime startTime, LocalTime endTime, OrganizationEntity organization) {

        ScheduleEntity schedule = new ScheduleEntity(onMonday, onTuesday, onWednesday, onThursday, onFriday, onSaturday, startTime, endTime);

        AttendanceGroupEntity attendanceGroup = new AttendanceGroupEntity(title, schedule, organization);

        return attendanceGroupRepository.save(attendanceGroup);
    }

    public List<UserAndDateDTO> getAttendanceUserByDatePattern(Long attendanceGroupId, String datePattern, OrganizationEntity organization) {


        AttendanceGroupEntity attendanceGroup = attendanceGroupRepository.getById(attendanceGroupId);

        List<AttendanceItemEntity> attendanceItemEntityList;

        if (organization == null){
            attendanceItemEntityList = attendanceItemRepository.getAttendanceItemsByDatePattern(Sort.by(Sort.Direction.ASC, "arrivalTime"),
                    datePattern,
                    attendanceGroup);
        } else {
            attendanceItemEntityList = attendanceItemRepository.getAttendanceItemsByDatePattern(Sort.by(Sort.Direction.ASC, "arrivalTime"),
                    datePattern,
                    organization);
        }

        List<UserAndDateDTO> userAndDateDTOList = new ArrayList<>();
        for (AttendanceItemEntity attendanceItem :
                attendanceItemEntityList) {
            UserAndDateDTO userAndDateDTO = UserMapper.getUserAndDateDTOFromAttendanceItem(attendanceItem);
            userAndDateDTOList.add(userAndDateDTO);
        }

        return userAndDateDTOList;
    }

    public AttendanceGroupEntity updateAttendanceGroup(Long attendanceGroupId, String title, Boolean onMonday,
                                                       Boolean onTuesday, Boolean onWednesday, Boolean onThursday,
                                                       Boolean onFriday, Boolean onSaturday, LocalTime startTime,
                                                       LocalTime endTime) {

        AttendanceGroupEntity attendanceGroup = attendanceGroupRepository.getById(attendanceGroupId);
        ScheduleEntity schedule = attendanceGroup.getSchedule();

        if (title != null){
            attendanceGroup.setTittle(title);
        }

        if (onMonday != null){
            schedule.setMonday(onMonday);
        }

        if (onTuesday != null){
            schedule.setTuesday(onTuesday);
        }

        if (onWednesday != null){
            schedule.setWednesday(onWednesday);
        }

        if (onThursday != null){
            schedule.setThursday(onThursday);
        }
        if (onFriday != null){
            schedule.setFriday(onFriday);
        }

        if (onSaturday != null){
            schedule.setSaturday(onSaturday);
        }

        if (startTime != null){
            schedule.setStartTime(startTime);
        }

        if (endTime != null){
            schedule.setEndTime(endTime);
        }

        attendanceGroup.setSchedule(schedule);
        return attendanceGroupRepository.save(attendanceGroup);
    }

    public AttendanceGroupDTOWithSchedule getAttendanceGroup(Long attendanceGroupId){

        AttendanceGroupEntity attendanceGroup = attendanceGroupRepository.getById(attendanceGroupId);

        return AttendanceGroupMapper.getAttendanceGroupDTOWithScheduleFromAttendanceGroupEntity(attendanceGroup);
    }

    public UserEntity putUserIntoAttendanceGroup(Long attendanceGroupId, Long userId) {

        AttendanceGroupEntity attendanceGroup = attendanceGroupRepository.getById(attendanceGroupId);
        UserEntity user = userRepository.getById(userId);

        user.setAttendanceGroup(attendanceGroup);

        return userRepository.save(user);
    }
}
