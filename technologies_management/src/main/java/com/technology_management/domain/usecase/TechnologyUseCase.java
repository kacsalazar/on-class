package com.technology_management.domain.usecase;

import com.technology_management.domain.api.TechnologyServicePort;
import com.technology_management.domain.model.Technology;
import com.technology_management.domain.spi.TechnologyPersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import static com.technology_management.domain.util.ValidateTechnology.validateTechnology;

@RequiredArgsConstructor
public class TechnologyUseCase implements TechnologyServicePort {

    private final TechnologyPersistencePort technologyPersistencePort;

    @Override
    public Mono<Technology> createTechnology(Technology technology, String messageId) {

        validateTechnology(technology);
        return technologyPersistencePort.findTechnologyByName(technology.getName())
                .flatMap(technologyFound ->
                    Mono.<Technology>error(new RuntimeException("Technology already exists: " + technologyFound.getName())))
                .switchIfEmpty(Mono.defer(() -> technologyPersistencePort.createTechnology(technology)));
    }
}
