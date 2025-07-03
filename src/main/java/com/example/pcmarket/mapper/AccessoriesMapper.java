package com.example.pcmarket.mapper;

import com.example.pcmarket.entity.AccessoriesEntity;
import com.example.pcmarket.payload.AccessoriesDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccessoriesMapper extends BaseMapper<AccessoriesDTO, AccessoriesEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    AccessoriesEntity toEntity(AccessoriesDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    AccessoriesDTO toDTO(AccessoriesEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    AccessoriesEntity update(AccessoriesEntity entity, AccessoriesDTO dto);
}
