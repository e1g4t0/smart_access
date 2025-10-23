package com.smart_access.service;

import com.smart_access.dto.UserDTOwithGroup;
import com.smart_access.dto.UserDTOwithGroupAndPagination;
import com.smart_access.entity.AttendanceGroupEntity;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.RoleEntity;
import com.smart_access.entity.UserEntity;
import com.smart_access.mapper.UserMapper;
import com.smart_access.repository.AttendanceGroupRepository;
import com.smart_access.repository.RoleRepository;
import com.smart_access.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserSerivce {

    @Autowired
    UserRepository userRepository;
    @Autowired
    private AttendanceGroupRepository attendanceGroupRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserEntity findByEmail(String email){

        return userRepository.findByEmail(email);
    }
    public UserEntity create(String firstName, String lastName, String middleName,
                             String password, String phoneNumber, String email,
                             Long attendanceGroupId, Long roleId) {

        RoleEntity role = roleRepository.getById(roleId);
        AttendanceGroupEntity attendanceGroup = attendanceGroupRepository.getById(attendanceGroupId);
        UserEntity user = new UserEntity(firstName, lastName, middleName, passwordEncoder.encode(password), phoneNumber, email, attendanceGroup);
        user.setRole(role);

        return userRepository.save(user);
    }

    public UserEntity changeLogin(String email, String newPassword) {

        UserEntity user = userRepository.findByEmail(email);

        user.setPassword(passwordEncoder.encode(newPassword));

        return userRepository.save(user);
    }

    public UserEntity updateUser(Long userId, String oldEmail, String firstName, String lastName,
                                 String middleName, String email, String phoneNumber, Long attendanceGroupId,
                                 Long roleId) {

        UserEntity user;
        if(userId != null){

            user = userRepository.findById(userId).get();
        } else {

            user = userRepository.findByEmail(oldEmail);
        }

        if(firstName != null){
            user.setFirstName(firstName);
        }

        if(lastName != null){
            user.setLastName(lastName);
        }

        if(middleName != null){
            user.setMiddleName(middleName);
        }

        if (email != null){
            user.setEmail(email);
        }

        if(phoneNumber != null){
            user.setPhoneNumber(phoneNumber);
        }

        if (attendanceGroupId != null){
            AttendanceGroupEntity attendanceGroup = attendanceGroupRepository.getById(attendanceGroupId);
            user.setAttendanceGroup(attendanceGroup);
        }

        if (roleId != null){
            RoleEntity role = roleRepository.findById(roleId).get();
            user.setRole(role);
        }

        return userRepository.save(user);
    }

    public UserDTOwithGroupAndPagination getUsersByAttendanceGroupPaginated(String searchQuery, Long attendanceGroupId, OrganizationEntity organization, Integer currentPage, Integer itemsPerPage) {

        List<UserDTOwithGroup> userDTOwithGroupList = new ArrayList<>();

        Pageable pageableQuery = PageRequest.of(currentPage, itemsPerPage);

        if(searchQuery == null){
            searchQuery = "";
        }

        List<UserEntity> userEntityList;
        int totalCountOfUsersByGroup;
        if (attendanceGroupId == null){
            userEntityList = userRepository.getUsersByOrganizationPaginated(pageableQuery, organization, searchQuery);
            totalCountOfUsersByGroup = userRepository.getUserCountByOrganization(organization, searchQuery);
        } else {
            userEntityList = userRepository.getUsersByUserGroupPaginated(pageableQuery, attendanceGroupId, searchQuery);
            totalCountOfUsersByGroup = userRepository.getUserCountByGroupWithLike(attendanceGroupId, searchQuery);
        }

        for (UserEntity userEntity :
                userEntityList) {

            UserDTOwithGroup userDTOwithGroup = UserMapper.getUserDTOwithGroupFromUserEntity(userEntity);
            userDTOwithGroupList.add(userDTOwithGroup);
        }

        int totalNumberOfPages = (int) Math.ceil((double) totalCountOfUsersByGroup / itemsPerPage);
        UserDTOwithGroupAndPagination userDTOwithGroupAndPagination = new UserDTOwithGroupAndPagination(userDTOwithGroupList,
                itemsPerPage,
                currentPage,
                totalNumberOfPages);

        return userDTOwithGroupAndPagination;
    }

    public UserDTOwithGroup getUserById(Long userId) {

        UserEntity userEntity = userRepository.getById(userId);

        return UserMapper.getUserDTOwithGroupFromUserEntity(userEntity);
    }

    public List<Long> findUserIdsByOrganization(OrganizationEntity organization){
        return userRepository.findUserIdByAttendanceGroupsOrganization(organization);
    }

    public UserEntity resetPassword(String email, String password) {

        UserEntity user = userRepository.findByEmail(email);
        user.setPassword(passwordEncoder.encode(password));

        return userRepository.save(user);
    }
}
