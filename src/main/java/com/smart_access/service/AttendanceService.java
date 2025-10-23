package com.smart_access.service;

import com.smart_access.dto.AttendanceGroupDTO;
import com.smart_access.dto.MonthDTO;
import com.smart_access.dto.UserDTOForLogin;
import com.smart_access.dto.UserDTOwithGroup;
import com.smart_access.entity.AttendanceGroupEntity;
import com.smart_access.entity.AttendanceItemEntity;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.UserEntity;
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
import java.util.ArrayList;
import java.util.List;

@Service
public class AttendanceService {

    private static final String COLOURS[] = {
            "#aaddff",
            "#ce4b99",
            "#b1c94e",
            "#f7f21a",
            "#7fff00",
            "#50c878",
            "#bdda57"
    };
    @Autowired
    private AttendanceItemRepository attendanceItemRepository;
    @Autowired
    private AttendanceGroupRepository attendanceGroupRepository;

    @Autowired
    private UserRepository userRepository;

    public List<MonthDTO> getDataByMonth(OrganizationEntity organization){

        List<MonthDTO> summaryAttendanceByMonth = new ArrayList<>();

        LocalDateTime currentDate = LocalDateTime.now();
        String currentYearAsString = String.valueOf(currentDate.getYear());

        for (int i = 1; i <= 12; i++) {

            String formattedMonth = (i < 10 ? "0" + i : "" + i);
            String yearAndMonth = currentYearAsString + "-" + formattedMonth + "-";

            int count = attendanceItemRepository.getAttendanceCountByMonth(yearAndMonth, organization);

            MonthDTO monthDTO = new MonthDTO(formattedMonth + "." + currentYearAsString, count);
            summaryAttendanceByMonth.add(monthDTO);
        }

        return summaryAttendanceByMonth;
    }

    public AttendanceItemEntity save(Long userId, LocalDateTime arrivalTime) {

        UserEntity user = userRepository.getById(userId);

        AttendanceItemEntity attendanceItem = new AttendanceItemEntity();
        attendanceItem.setUser(user);
        attendanceItem.setArrivalTime(arrivalTime);

        return attendanceItemRepository.save(attendanceItem);
    }

    public List<AttendanceGroupDTO> getAttendanceCountByGroupAsList(OrganizationEntity organization) {

        List<AttendanceGroupEntity> attendanceGroupByOrganization = attendanceGroupRepository.findByOrganizationId(organization.getId());
        List<AttendanceGroupDTO> attendanceGroupDTOS = new ArrayList<>();

        LocalDateTime currentDate = LocalDateTime.now();
        String currentYearAsString = String.valueOf(currentDate.getYear());

        for (int i = 0; i < attendanceGroupByOrganization.size(); i++) {

            int attendanceCount = attendanceItemRepository.getAttendanceCountByGroup(currentYearAsString, attendanceGroupByOrganization.get(i));

            AttendanceGroupDTO attendanceGroupDTO = new AttendanceGroupDTO(
                    COLOURS[i % COLOURS.length],
                    attendanceGroupByOrganization.get(i).getTittle(),
                    attendanceCount);

            attendanceGroupDTOS.add(attendanceGroupDTO);
        }
        return attendanceGroupDTOS;
    }

    public List<UserDTOwithGroup> getLastUsers(OrganizationEntity organization, int numberOfRecords){

        List<UserDTOwithGroup> lastUsers = new ArrayList<>();

        Pageable pageableQuery = PageRequest.of(0, numberOfRecords, Sort.Direction.DESC, "id");

        List<AttendanceItemEntity> attendanceItemsOfLastUsers = attendanceItemRepository.getLastUsers(pageableQuery, organization);

        for (AttendanceItemEntity attendanceItem :
                attendanceItemsOfLastUsers) {

            UserDTOwithGroup userDTOwithGroup = UserMapper.getUserDTOwithGroupFromUserEntityAndAttendanceItemAndAttendanceGrop(attendanceItem);
            lastUsers.add(userDTOwithGroup);
        }

        return lastUsers;
    }

    public List<UserDTOwithGroup> getLastUsers(AttendanceGroupEntity attendanceGroup, int numberOfRecords){

        List<UserDTOwithGroup> lastUsers = new ArrayList<>();

        Pageable pageableQuery = PageRequest.of(0, numberOfRecords, Sort.Direction.DESC, "id");

        List<AttendanceItemEntity> attendanceItemsOfLastUsers = attendanceItemRepository.getLastUsers(pageableQuery, attendanceGroup);

        for (AttendanceItemEntity attendanceItem :
                attendanceItemsOfLastUsers) {

            UserDTOwithGroup userDTOwithGroup = UserMapper.getUserDTOwithGroupFromUserEntityAndAttendanceItemAndAttendanceGrop(attendanceItem);
            lastUsers.add(userDTOwithGroup);
        }

        return lastUsers;
    }
}
