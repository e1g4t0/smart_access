package com.smart_access.repository;

import com.smart_access.dto.UserDTOwithGroup;
import com.smart_access.entity.AttendanceGroupEntity;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.UserEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);
    @Query("SELECT count(us) FROM UserEntity us WHERE us.attendanceGroup = :att_gr")
    int getUserCountByGroup(@Param("att_gr") AttendanceGroupEntity attendanceGroup);
    @Query("SELECT count(us) FROM UserEntity us WHERE us.attendanceGroup.organization = :org AND CONCAT(us.firstName, ' ', us.lastName) LIKE %:search_query%")
    int getUserCountByOrganization(@Param("org") OrganizationEntity organization, @Param("search_query") String searchQuery);
    @Query("SELECT us FROM UserEntity us WHERE us.attendanceGroup.organization = :org AND CONCAT(us.firstName, ' ', us.lastName) LIKE %:search_query%")
    List<UserEntity> getUsersByOrganizationPaginated(Pageable pageable, @Param("org") OrganizationEntity organization, @Param("search_query") String searchQuery);

    @Query("SELECT count(us) FROM UserEntity us WHERE us.attendanceGroup.id = :att_gr_id AND CONCAT(us.firstName, ' ', us.lastName) LIKE %:search_query%")
    int getUserCountByGroupWithLike(@Param("att_gr_id") Long attendanceGroupId, @Param("search_query") String searchQuery);
    @Query("SELECT us FROM UserEntity us WHERE us.attendanceGroup.id = :att_gr_id AND CONCAT(us.firstName, ' ', us.lastName) LIKE %:search_query%")
    List<UserEntity> getUsersByUserGroupPaginated(Pageable pageable, @Param("att_gr_id") Long attendanceGroupId, @Param("search_query") String searchQuery);
    @Query("SELECT us.id FROM UserEntity us WHERE us.attendanceGroup.organization = :org")
    List<Long> findUserIdByAttendanceGroupsOrganization(@Param("org") OrganizationEntity organization);
}
