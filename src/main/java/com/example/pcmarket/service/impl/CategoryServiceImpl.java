package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.CategoryEntity;
import com.example.pcmarket.mapper.CategoryMapper;
import com.example.pcmarket.payload.CategoryDTO;
import com.example.pcmarket.repository.CategoryRepository;
import com.example.pcmarket.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl
        extends BaseServiceImpl<CategoryRepository, CategoryMapper, CategoryDTO, CategoryEntity>
        implements CategoryService {

    public CategoryServiceImpl(CategoryRepository repository, CategoryMapper mapper) {
        super(repository, mapper);
    }



}
