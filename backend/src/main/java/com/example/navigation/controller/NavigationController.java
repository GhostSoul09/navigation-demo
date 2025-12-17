package com.example.navigation.controller;

import com.example.navigation.model.Category;
import com.example.navigation.service.NavigationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow frontend to call
public class NavigationController {

    @Autowired
    private NavigationService navigationService;

    @GetMapping("/categories")
    public List<Category> getCategories() {
        log.info("Received request for /api/categories");
        return navigationService.getNavigationData();
    }
}
