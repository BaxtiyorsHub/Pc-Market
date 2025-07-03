package com.example.pcmarket.mapper;

import com.example.pcmarket.entity.TvEntity;
import com.example.pcmarket.payload.TvDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TvMapper extends BaseMapper<TvDTO, TvEntity> {

    @Override
    @Mapping(target = "id", ignore = true)
    TvDTO toDTO(TvEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    TvEntity update(TvEntity entity, TvDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    TvEntity toEntity(TvDTO dto);
}
