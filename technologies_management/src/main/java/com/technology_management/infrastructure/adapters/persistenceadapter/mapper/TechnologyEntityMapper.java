package com.technology_management.infrastructure.adapters.persistenceadapter.mapper;

import com.technology_management.domain.model.Technology;
import com.technology_management.infrastructure.adapters.persistenceadapter.entity.TechnologyEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TechnologyEntityMapper {

    public static Technology toModel(TechnologyEntity entity) {
        return Technology.builder()
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }

    public static TechnologyEntity toEntity(Technology technology) {
        return TechnologyEntity.builder()
                .name(technology.getName())
                .description(technology.getDescription())
                .build();
    }
}
