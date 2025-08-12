package com.technology_management.domain.api;

import com.technology_management.domain.model.Technology;
import reactor.core.publisher.Mono;

public interface TechnologyServicePort {
    Mono<Technology> createTechnology(Technology technology, String messageId);
}
