package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.AccessoriesEntity;
import com.example.pcmarket.payload.AccessoriesDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AccessoriesMapper extends BaseMapper<AccessoriesDTO, AccessoriesEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    AccessoriesEntity toEntity(AccessoriesDTO dto);

    @Override
    AccessoriesDTO toDTO(AccessoriesEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    AccessoriesEntity update(@MappingTarget AccessoriesEntity entity, AccessoriesDTO dto);
}
