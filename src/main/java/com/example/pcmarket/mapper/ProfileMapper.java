package com.example.pcmarket.mapper;

import com.example.pcmarket.base.BaseMapper;
import com.example.pcmarket.entity.ProfileEntity;
import com.example.pcmarket.payload.ProfileDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProfileMapper extends BaseMapper<ProfileDTO, ProfileEntity> {
    @Override
    @Mapping(target = "password", ignore = true)
    ProfileDTO toDTO(ProfileEntity entity);

    @Override
    @Mapping(target = "id", ignore = true)
    ProfileEntity toEntity(ProfileDTO dto);

    @Override
    @Mapping(target = "id", ignore = true)
    ProfileEntity update(@MappingTarget ProfileEntity entity, ProfileDTO dto);

}
