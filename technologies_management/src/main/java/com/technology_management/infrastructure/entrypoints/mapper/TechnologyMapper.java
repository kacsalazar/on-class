package com.technology_management.infrastructure.entrypoints.mapper;

import com.technology_management.domain.model.Technology;
import com.technology_management.infrastructure.entrypoints.dto.request.TechnologyRequest;
import com.technology_management.infrastructure.entrypoints.dto.response.TechnologyResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TechnologyMapper {

    public static Technology toTechnology(TechnologyRequest technologyRequest) {
        return Technology.builder()
                .name(technologyRequest.getName())
                .description(technologyRequest.getDescription())
                .build();
    }

    public static TechnologyResponse toTechnologyResponse(Technology technology) {
        return TechnologyResponse.builder()
                .name(technology.getName())
                .description(technology.getDescription())
                .build();
    }
}
