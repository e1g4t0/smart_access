package com.smart_access.repository;

import com.smart_access.entity.AttendanceGroupEntity;
import com.smart_access.entity.AttendanceItemEntity;
import com.smart_access.entity.OrganizationEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceItemRepository extends JpaRepository<AttendanceItemEntity, Long> {

    @Query("SELECT count(att) FROM AttendanceItemEntity att WHERE att.user.attendanceGroup.organization = :org AND cast(att.arrivalTime as text) LIKE :yearAndMonth%")
    int getAttendanceCountByMonth(@Param("yearAndMonth") String yearAndMonth, @Param("org") OrganizationEntity organization);

    @Query("SELECT count(att) FROM AttendanceItemEntity att WHERE att.user.attendanceGroup = :att_gr AND cast(att.arrivalTime as text) LIKE :year%")
    int getAttendanceCountByGroup(@Param("year") String year, @Param("att_gr") AttendanceGroupEntity attendanceGroup);

    @Query("SELECT att FROM AttendanceItemEntity att WHERE att.user.attendanceGroup.organization = :org ORDER BY att.id DESC")
    List<AttendanceItemEntity> getLastUsers(Pageable pageable , @Param("org") OrganizationEntity organization);
    @Query("SELECT att FROM AttendanceItemEntity att WHERE att.user.attendanceGroup = :att_gr ORDER BY att.id DESC")
    List<AttendanceItemEntity> getLastUsers(Pageable pageable , @Param("att_gr") AttendanceGroupEntity attendanceGroup);

    @Query("SELECT att FROM AttendanceItemEntity att WHERE att.user.attendanceGroup = :att_gr AND cast(att.arrivalTime as text) LIKE :date_pattern%")
    List<AttendanceItemEntity> getAttendanceItemsByDatePattern(Sort sortBy, @Param("date_pattern") String datePattern, @Param("att_gr") AttendanceGroupEntity attendanceGroup);
    @Query("SELECT att FROM AttendanceItemEntity att WHERE att.user.attendanceGroup.organization = :org AND cast(att.arrivalTime as text) LIKE :date_pattern%")
    List<AttendanceItemEntity> getAttendanceItemsByDatePattern(Sort sortBy, @Param("date_pattern") String datePattern, @Param("org") OrganizationEntity organization);
}
