package com.smart_access.service;

import com.smart_access.dto.TagDTO;
import com.smart_access.entity.OrganizationEntity;
import com.smart_access.entity.TourniquetTagEntity;
import com.smart_access.mapper.TourniquetMapper;
import com.smart_access.repository.TourniquetTagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TourniquetTagService {

    @Autowired
    private TourniquetTagRepository tourniquetTagRepository;

    public List<TagDTO> findAllTagsInOrganization(OrganizationEntity organization){

        List<TourniquetTagEntity> tourniquetTagEntityList = tourniquetTagRepository.findByOrganization(organization);

        return tourniquetTagEntityList.stream().map(TourniquetMapper::getTagDTOFromTourniquetTagEntity).toList();
    }

    public TourniquetTagEntity createTag(String tagTittle, OrganizationEntity organization){

        TourniquetTagEntity tourniquetTag = new TourniquetTagEntity(tagTittle, organization);
        return tourniquetTagRepository.save(tourniquetTag);
    }

    public TourniquetTagEntity updateTag(Long tagId, String tagTittle){

        TourniquetTagEntity tourniquetTag = tourniquetTagRepository.getById(tagId);

        tourniquetTag.setTagTittle(tagTittle);

        return tourniquetTagRepository.save(tourniquetTag);
    }

    public void deleteTag(Long tagId) {
        tourniquetTagRepository.deleteById(tagId);
    }
}