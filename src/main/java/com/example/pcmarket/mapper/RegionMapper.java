package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.RegionEntity;
import com.example.pcmarket.payload.RegionDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RegionMapper extends BaseMapper<RegionDTO, RegionEntity> {
    @Override
    RegionDTO toDTO(RegionEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "visible", ignore = true)
    RegionEntity toEntity(RegionDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "visible", ignore = true)
    RegionEntity update(@MappingTarget RegionEntity entity, RegionDTO dto);
}
