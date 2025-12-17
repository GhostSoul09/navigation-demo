package com.example.navigation.service;

import com.example.navigation.mapper.CategoryMapper;
import com.example.navigation.model.Category;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class NavigationService {

    @Autowired
    private CategoryMapper categoryMapper;

    public List<Category> getNavigationData() {
        log.info("Starting to fetch navigation data...");
        long startTime = System.currentTimeMillis();

        List<Category> categories = categoryMapper.findAllWithSites();

        long duration = System.currentTimeMillis() - startTime;
        log.info("Successfully fetched {} categories with sites.", categories.size());

        // Detailed log of fetched data
        for (Category cat : categories) {
            log.debug("Category: [{}], Sites count: [{}]", cat.getName(),
                    (cat.getSites() != null ? cat.getSites().size() : 0));
        }

        log.info("Navigation data fetch completed in {} ms.", duration);
        return categories;
    }
}
