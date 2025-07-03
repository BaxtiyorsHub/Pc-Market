package com.example.pcmarket.mapper;

import com.example.pcmarket.entity.PeripheralEntity;
import com.example.pcmarket.payload.PeripheralDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PeripheralMapper extends BaseMapper<PeripheralDTO, PeripheralEntity> {
    @Override
    @Mapping(target = "id", ignore = true)
    PeripheralEntity toEntity(PeripheralDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    PeripheralDTO toDTO(PeripheralEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    PeripheralEntity update(PeripheralEntity entity, PeripheralDTO dto);
}
