package com.technology_management.infrastructure.adapters.persistenceadapter;

import com.technology_management.domain.model.Technology;
import com.technology_management.domain.spi.TechnologyPersistencePort;
import com.technology_management.infrastructure.adapters.persistenceadapter.mapper.TechnologyEntityMapper;
import com.technology_management.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class TechnologyPersistenceAdapter implements TechnologyPersistencePort {

    private final TechnologyRepository technologyRepository;

    @Override
    public Mono<Technology> createTechnology(Technology technology) {
        return technologyRepository.save(TechnologyEntityMapper.toEntity(technology))
                .map(TechnologyEntityMapper::toModel);
    }

    @Override
    public Mono<Technology> findTechnologyByName(String name) {
        return technologyRepository.findByName(name)
                .map(TechnologyEntityMapper::toModel);
    }
}
