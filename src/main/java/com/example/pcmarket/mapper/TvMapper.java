package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.TvEntity;
import com.example.pcmarket.payload.TvDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TvMapper extends BaseMapper<TvDTO, TvEntity> {

    @Override
    @Mapping(target = "id", ignore = true)
    TvEntity toEntity(TvDTO dto);

    @Override
    TvDTO toDTO(TvEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    TvEntity update(@MappingTarget TvEntity entity, TvDTO dto);
}
