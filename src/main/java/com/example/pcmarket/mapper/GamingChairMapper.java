package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.GamingChairEntity;
import com.example.pcmarket.payload.GamingChairDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GamingChairMapper extends BaseMapper<GamingChairDTO, GamingChairEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    GamingChairEntity toEntity(GamingChairDTO dto);

    @Override
    GamingChairDTO toDTO(GamingChairEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    GamingChairEntity update(@MappingTarget GamingChairEntity entity, GamingChairDTO dto);
}
