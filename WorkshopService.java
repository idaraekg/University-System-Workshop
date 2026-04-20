package com.example.UniversityWorkshopSystem.Service;

import com.example.UniversityWorkshopSystem.dto.Request.CreateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Request.UpdateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Response.RegistrationResponse;
import com.example.UniversityWorkshopSystem.dto.Response.WorkshopResponse;

import java.util.List;

public interface WorkshopService {

    WorkshopResponse createWorkshop(CreateWorkshopRequest request);

    WorkshopResponse updateWorkshop(Long id, UpdateWorkshopRequest request);

    void cancelWorkshop(Long id);

    WorkshopResponse getWorkshopById(Long id);

    List<WorkshopResponse> getAllWorkshops();

    List<RegistrationResponse> getRegistrationsForWorkshop(Long workshopId);
}
