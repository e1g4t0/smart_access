package com.smart_access.repository;

import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.TourniquetEntity;
import com.smart_access.entity.TourniquetTagEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TourniquetRepository extends JpaRepository<TourniquetEntity, Long> {

    List<TourniquetEntity> findByTourniquetTagId(Long tourniquetTagId);

    List<TourniquetEntity> findByOrganization(OrganizationEntity organization);
}
