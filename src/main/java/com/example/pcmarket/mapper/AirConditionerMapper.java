package com.example.pcmarket.mapper;

import com.example.pcmarket.entity.AirConditionerEntity;
import com.example.pcmarket.payload.AirConditionerDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AirConditionerMapper extends BaseMapper<AirConditionerDTO, AirConditionerEntity>{

    @Override
    @Mapping(target = "id", ignore = true)
    AirConditionerEntity toEntity(AirConditionerDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    AirConditionerDTO toDTO(AirConditionerEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    AirConditionerEntity update(AirConditionerEntity entity, AirConditionerDTO dto);
}
