package com.smart_access.repository;

import com.smart_access.entity.AttendanceGroupEntity;
import com.smart_access.entity.AttendanceItemEntity;
import com.smart_access.entity.OrganizationEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceGroupRepository extends JpaRepository<AttendanceGroupEntity, Long> {

    List<AttendanceGroupEntity> findByOrganizationId(Long organizationId);

    @Query("SELECT att_gr FROM AttendanceGroupEntity att_gr WHERE att_gr.organization = :org")
    List<AttendanceGroupEntity> findAllByOrganization(Pageable pageable, @Param("org") OrganizationEntity organization);
    @Query("SELECT att_gr FROM AttendanceGroupEntity att_gr WHERE att_gr.organization = :org AND att_gr.tittle LIKE %:search_query%")
    List<AttendanceGroupEntity> findAllByOrganization(Pageable pageable, @Param("org") OrganizationEntity organization,
                                                      @Param("search_query") String searchQuery);

    @Query("SELECT count(att_gr) FROM AttendanceGroupEntity att_gr WHERE att_gr.organization = :org")
    int countAllByOrganization(@Param("org") OrganizationEntity organization);
    @Query("SELECT count(att_gr) FROM AttendanceGroupEntity att_gr WHERE att_gr.organization = :org AND att_gr.tittle LIKE %:search_query%")
    int countAllByOrganization(@Param("org") OrganizationEntity organization, @Param("search_query") String searchQuery);

    @Query("SELECT att_gr.tittle FROM AttendanceGroupEntity att_gr WHERE att_gr.id = :org_id")
    String findAttendanceGroupNameByGroupId(@Param("org_id") Long organizationId);
}
