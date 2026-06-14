package com.basketballmanager.auth.mapper;

import com.basketballmanager.auth.domain.User;
import com.basketballmanager.auth.dto.UserResponse;
import org.mapstruct.Mapper;

/**
 * Maps user domain objects to API DTOs.
 */
@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);
}
