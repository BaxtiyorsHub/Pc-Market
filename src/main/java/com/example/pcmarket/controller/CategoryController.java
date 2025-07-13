package com.example.pcmarket.controller;

import com.example.pcmarket.entity.CategoryEntity;
import com.example.pcmarket.payload.CategoryDTO;
import com.example.pcmarket.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping("/create")
    public ResponseEntity<CategoryDTO> createCategory(
            @RequestBody CategoryDTO categoryDTO) {
        return ResponseEntity.ok(categoryService.create(categoryDTO));
    }

    /*@PutMapping("/update")
    public ResponseEntity<CategoryDTO>*/
}
