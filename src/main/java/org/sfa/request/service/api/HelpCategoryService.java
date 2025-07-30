package org.sfa.request.service.api;

import org.sfa.request.dto.HelpCategoryDto;
import org.sfa.request.model.entity.HelpCategory;

import java.util.List;

public interface HelpCategoryService {
    List<HelpCategory> getCategoriesByCatId(String catId);
    List<HelpCategoryDto> getAllHierarchicalCategories();

}
