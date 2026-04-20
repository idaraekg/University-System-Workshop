package com.example.UniversityWorkshopSystem.Service;

import com.example.UniversityWorkshopSystem.dto.Request.RegisterUserRequest;
import com.example.UniversityWorkshopSystem.dto.Response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse registerUser(RegisterUserRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();

    void deleteUser(Long id);
}