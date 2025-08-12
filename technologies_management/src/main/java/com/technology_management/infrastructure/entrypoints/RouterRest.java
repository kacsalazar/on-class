package com.technology_management.infrastructure.entrypoints;

import org.springframework.context.annotation.Configuration;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    /*@Bean
    public RouterFunction<ServerResponse> routerFunction(UserHandlerImpl userHandler) {
        return route(POST("/user"), userHandler::createUser);
    }*/
}
