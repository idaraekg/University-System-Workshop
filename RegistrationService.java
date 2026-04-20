package com.example.UniversityWorkshopSystem.Service;

import com.example.UniversityWorkshopSystem.dto.Response.RegistrationResponse;

import java.util.List;

public interface RegistrationService {

    RegistrationResponse registerForWorkshop(Long workshopId, String userEmail);

    void cancelRegistration(Long registrationId, String userEmail, boolean isAdmin);

    List<RegistrationResponse> getMyRegistrations(String userEmail);

    RegistrationResponse getRegistrationById(Long id);

    List<RegistrationResponse> getAllRegistrations();
}