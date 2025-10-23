package com.smart_access.repository;

import com.smart_access.entity.LatestQueryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LatestQueryRepository extends JpaRepository<LatestQueryEntity, Long> {
}
