package com.smart_access.service;

import com.smart_access.entity.*;
import com.smart_access.repository.AttendanceGroupRepository;
import com.smart_access.repository.OrganizationRepository;
import com.smart_access.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class OrganizationService {
    private final OrganizationRepository organizationRepository;
    private final AttendanceGroupRepository attendanceGroupRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    @Autowired
    public OrganizationService(OrganizationRepository organizationRepository, AttendanceGroupRepository attendanceGroupRepository, UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.organizationRepository = organizationRepository;
        this.attendanceGroupRepository = attendanceGroupRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public OrganizationEntity create(String firstName,String lastName, String email, String phoneNumber, String title, String password){

        UserEntity userEntity = new UserEntity();
        userEntity.setFirstName(firstName);
        userEntity.setLastName(lastName);
        userEntity.setEmail(email);
        userEntity.setPhoneNumber(phoneNumber);
        RoleEntity role = new RoleEntity(4L, "owner");
        userEntity.setRole(role);
        userEntity.setPassword(passwordEncoder.encode(password));

        OrganizationEntity organization = new OrganizationEntity(email, title);

        ScheduleEntity schedule = new ScheduleEntity(true, true,true,true,
                true,true, LocalTime.of(8, 0, 0, 0), LocalTime.of(18, 0, 0, 0));


        AttendanceGroupEntity attendanceGroup = new AttendanceGroupEntity("ADMINISTRATORS", schedule, organization);
        userEntity.setAttendanceGroup(attendanceGroup);
        organizationRepository.save(organization);
        attendanceGroupRepository.save(attendanceGroup);
        userRepository.save(userEntity);

        return organization;
    }
}
