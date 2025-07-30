package org.sfa.request.service.impl;


import org.sfa.request.dto.HelpCategoryDto;
import org.sfa.request.model.entity.HelpCategory;
import org.sfa.request.repository.HelpCategoryRepository;
import org.sfa.request.service.api.HelpCategoryService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HelpCategoryServiceImpl implements HelpCategoryService {

    private final HelpCategoryRepository helpCategoryRepository;

    public HelpCategoryServiceImpl(HelpCategoryRepository helpCategoryRepository) {
        this.helpCategoryRepository = helpCategoryRepository;
    }

    @Override
    public List<HelpCategory> getCategoriesByCatId(String catId) {
        return helpCategoryRepository.findByCatIdStartingWith(catId);
    }

    @Override
    public List<HelpCategoryDto> getAllHierarchicalCategories() {
        List<HelpCategory> allCategories = helpCategoryRepository.findAll();

        // Convert to DTO map
        Map<String, HelpCategoryDto> dtoMap = new HashMap<>();
        for (HelpCategory cat : allCategories) {
            dtoMap.put(cat.getCatId(), new HelpCategoryDto(cat));
        }

        // Build hierarchy
        List<HelpCategoryDto> rootCategories = new ArrayList<>();

        for (HelpCategoryDto dto : dtoMap.values()) {
            String catId = dto.getCatId();
            int lastDot = catId.lastIndexOf(".");
            if (lastDot == -1) {
                rootCategories.add(dto); // It's a root node (e.g. 1, 2, 3)
            } else {
                String parentId = catId.substring(0, lastDot);
                HelpCategoryDto parent = dtoMap.get(parentId);
                if (parent != null) {
                    parent.getSubCategories().add(dto);
                } else {
                    rootCategories.add(dto); // fallback if no parent found
                }
            }
        }

        return rootCategories;
    }

}
