package com.technology_management.infrastructure.entrypoints.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TechnologyResponse {

    private String name;
    private String description;

}
