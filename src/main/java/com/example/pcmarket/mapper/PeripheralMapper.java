package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.CaseForPcEntity;
import com.example.pcmarket.payload.PeripheralDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PeripheralMapper extends BaseMapper<PeripheralDTO, CaseForPcEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    CaseForPcEntity toEntity(PeripheralDTO dto);

    @Override
    PeripheralDTO toDTO(CaseForPcEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    CaseForPcEntity update(@MappingTarget CaseForPcEntity entity, PeripheralDTO dto);
}
