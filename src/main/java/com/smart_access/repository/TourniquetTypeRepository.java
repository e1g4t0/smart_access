package com.smart_access.repository;

import com.smart_access.entity.TourniquetTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TourniquetTypeRepository extends JpaRepository<TourniquetTypeEntity, Long> {
}
