package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.PlayStationEntity;
import com.example.pcmarket.payload.PlayStationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PlayStationMapper extends BaseMapper<PlayStationDTO, PlayStationEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    PlayStationEntity toEntity(PlayStationDTO dto);

    @Override
    PlayStationDTO toDTO(PlayStationEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    PlayStationEntity update(@MappingTarget PlayStationEntity entity, PlayStationDTO dto);
}
