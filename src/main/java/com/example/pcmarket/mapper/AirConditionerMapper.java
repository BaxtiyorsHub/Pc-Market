package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.AirConditionerEntity;
import com.example.pcmarket.payload.AirConditionerDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AirConditionerMapper extends BaseMapper<AirConditionerDTO, AirConditionerEntity> {

    @Override
    @Mapping(target = "id", ignore = true)
    AirConditionerEntity toEntity(AirConditionerDTO dto);

    @Override
    AirConditionerDTO toDTO(AirConditionerEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    AirConditionerEntity update(@MappingTarget AirConditionerEntity entity, AirConditionerDTO dto);
}
