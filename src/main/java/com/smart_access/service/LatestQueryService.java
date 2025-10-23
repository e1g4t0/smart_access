package com.smart_access.service;

import com.smart_access.entity.LatestQueryEntity;
import com.smart_access.repository.LatestQueryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LatestQueryService {

    private final LatestQueryRepository latestQueryRepository;

    @Autowired
    public LatestQueryService(LatestQueryRepository latestQueryRepository) {
        this.latestQueryRepository = latestQueryRepository;
    }

    public LatestQueryEntity updateLatestQuery(Long controllerId){

        LatestQueryEntity latestQueryEntity = new LatestQueryEntity(controllerId, LocalDateTime.now());

        return latestQueryRepository.save(latestQueryEntity);
    }

}
