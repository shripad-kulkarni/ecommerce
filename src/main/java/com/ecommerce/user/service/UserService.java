package com.ecommerce.user.service;

import com.ecommerce.user.dto.request.ChangePasswordRequest;
import com.ecommerce.user.dto.request.UpdateAccountStatusRequest;
import com.ecommerce.user.dto.request.UpdateProfileRequest;
import com.ecommerce.user.dto.response.UserProfileResponse;

import java.util.List;

public interface UserService {

    UserProfileResponse getCurrentUser(String email);

    UserProfileResponse updateCurrentUser(String email, UpdateProfileRequest request);

    void changePassword(String email, ChangePasswordRequest request);

    UserProfileResponse getUserById(Long id);

    List<UserProfileResponse> getAllUsers();

    UserProfileResponse updateUserStatus(Long id, UpdateAccountStatusRequest request);

    void deactivateCurrentUser(String email);
}
