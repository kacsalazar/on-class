package com.technology_management.domain.api;

import com.technology_management.domain.model.User;
import reactor.core.publisher.Mono;

public interface UserServicePort {
    Mono<User> registerUser(User user, String messageId);
}
