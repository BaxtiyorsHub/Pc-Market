package com.example.pcmarket.mapper;

import com.example.pcmarket.entity.PlayStationEntity;
import com.example.pcmarket.payload.PlayStationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PlayStationMapper extends BaseMapper<PlayStationDTO, PlayStationEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    PlayStationEntity toEntity(PlayStationDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    PlayStationDTO toDTO(PlayStationEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    PlayStationEntity update(PlayStationEntity entity, PlayStationDTO dto);
}
