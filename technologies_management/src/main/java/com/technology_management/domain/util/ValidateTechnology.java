package com.technology_management.domain.util;

import com.technology_management.domain.model.Technology;
import lombok.experimental.UtilityClass;
import reactor.core.publisher.Mono;

@UtilityClass
public class ValidateTechnology {

    public static void validateTechnology(Technology technology) {
        if (technology.getName() == null || technology.getName().isBlank()) {
            Mono.error(new IllegalArgumentException("El nombre es obligatorio"));
        }

        if (technology.getName().length() > 50) {
            Mono.error(new IllegalArgumentException("El nombre no puede tener más de 50 caracteres"));
        }

        if (technology.getDescription() == null || technology.getDescription().isBlank()) {
            Mono.error(new IllegalArgumentException("La descripción es obligatoria"));
        }

        if (technology.getDescription().length() > 90) {
            Mono.error(new IllegalArgumentException("La descripción no puede tener más de 90 caracteres"));
        }
    }

}
