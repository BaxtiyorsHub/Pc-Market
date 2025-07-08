package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.CategoryEntity;
import com.example.pcmarket.payload.CategoryDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper extends BaseMapper<CategoryDTO, CategoryEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    CategoryDTO toDTO(CategoryEntity entity);

    @Override
    CategoryEntity toEntity(CategoryDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    CategoryEntity update(@MappingTarget CategoryEntity entity, CategoryDTO dto);
}
