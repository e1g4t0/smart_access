package com.smart_access.repository;

import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.TourniquetTagEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TourniquetTagRepository extends JpaRepository<TourniquetTagEntity, Long> {

    List<TourniquetTagEntity> findDistinctByTourniquetsOrganization(OrganizationEntity organization);

    List<TourniquetTagEntity> findByOrganization(OrganizationEntity organization);
}
