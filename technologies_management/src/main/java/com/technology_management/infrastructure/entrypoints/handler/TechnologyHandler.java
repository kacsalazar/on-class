package com.technology_management.infrastructure.entrypoints.handler;

import com.technology_management.domain.api.TechnologyServicePort;
import com.technology_management.infrastructure.entrypoints.dto.request.TechnologyRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;

import static com.technology_management.infrastructure.entrypoints.mapper.TechnologyMapper.toTechnology;
import static com.technology_management.infrastructure.entrypoints.mapper.TechnologyMapper.toTechnologyResponse;
import static com.technology_management.infrastructure.entrypoints.util.Constants.X_MESSAGE_ID;

//un handler es una clase que define métodos para manejar peticiones HTTP (GET, POST, etc.)
@Component
@RequiredArgsConstructor
public class TechnologyHandler {

    private final TechnologyServicePort technologyServicePort;

    public Mono<ServerResponse> createTechnology(ServerRequest request){
        String messageId = getMessageId(request);
        return request.bodyToMono(TechnologyRequest.class)
                .flatMap(technology -> technologyServicePort.createTechnology(toTechnology(technology), messageId))
                        .flatMap(technologyResponse -> ServerResponse.status(HttpStatus.CREATED)
                                .contentType(MediaType.APPLICATION_JSON).bodyValue(toTechnologyResponse(technologyResponse)))
                        .onErrorResume(e -> {
                            HttpStatus status = (e instanceof IllegalArgumentException || e instanceof IllegalStateException)
                                    ? HttpStatus.BAD_REQUEST
                                    : HttpStatus.INTERNAL_SERVER_ERROR;

                            return ServerResponse.status(status)
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .bodyValue(Map.of("error", e.getMessage()));
                        });
    }

    private String getMessageId(ServerRequest serverRequest) {
        return serverRequest.headers().firstHeader(X_MESSAGE_ID);
    }
}
