package com.ecommerce.service;

import com.ecommerce.dto.request.UpdateUserRequest;
import com.ecommerce.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse getCurrentUserProfile(String email);
    UserResponse updateCurrentUserProfile(String email, UpdateUserRequest request);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
}
