package com.technology_management.domain.spi;

import com.technology_management.domain.model.Technology;
import reactor.core.publisher.Mono;

public interface TechnologyPersistencePort {

    Mono<Technology> createTechnology(Technology technology);
    Mono<Technology> findTechnologyByName(String name);
}
