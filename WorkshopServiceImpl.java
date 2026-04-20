package com.example.UniversityWorkshopSystem.Service;

import com.example.UniversityWorkshopSystem.Exception.ResourceNotFoundException;
import com.example.UniversityWorkshopSystem.Model.Registration;
import com.example.UniversityWorkshopSystem.Model.Workshop;
import com.example.UniversityWorkshopSystem.Model.WorkshopStatus;
import com.example.UniversityWorkshopSystem.Repository.RegistrationRepository;
import com.example.UniversityWorkshopSystem.Repository.WorkshopRepository;
import com.example.UniversityWorkshopSystem.dto.Request.CreateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Request.UpdateWorkshopRequest;
import com.example.UniversityWorkshopSystem.dto.Response.RegistrationResponse;
import com.example.UniversityWorkshopSystem.dto.Response.WorkshopResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WorkshopServiceImpl implements WorkshopService {

    private final WorkshopRepository workshopRepository;
    private final RegistrationRepository registrationRepository;

    public WorkshopServiceImpl(WorkshopRepository workshopRepository,
                               RegistrationRepository registrationRepository) {
        this.workshopRepository = workshopRepository;
        this.registrationRepository = registrationRepository;
    }

    @Override
    @Transactional
    public WorkshopResponse createWorkshop(CreateWorkshopRequest request) {
        Workshop workshop = new Workshop();
        workshop.setTitle(request.getTitle());
        workshop.setDescription(request.getDescription());
        workshop.setLocation(request.getLocation());
        workshop.setStartDateTime(request.getStartDateTime());
        workshop.setTotalSeats(request.getTotalSeats());
        workshop.setSeatsRemaining(request.getTotalSeats());
        workshop.setStatus(WorkshopStatus.ACTIVE);

        Workshop savedWorkshop = workshopRepository.save(workshop);
        return toResponse(savedWorkshop);
    }

    @Override
    @Transactional
    public WorkshopResponse updateWorkshop(Long id, UpdateWorkshopRequest request) {
        Workshop workshop = workshopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop not found with id: " + id));

        int seatsUsed = workshop.getTotalSeats() - workshop.getSeatsRemaining();

        if (request.getTotalSeats() < seatsUsed) {
            throw new RuntimeException("Total seats cannot be less than the number of already registered attendees");
        }

        workshop.setTitle(request.getTitle());
        workshop.setDescription(request.getDescription());
        workshop.setLocation(request.getLocation());
        workshop.setStartDateTime(request.getStartDateTime());
        workshop.setTotalSeats(request.getTotalSeats());
        workshop.setSeatsRemaining(request.getTotalSeats() - seatsUsed);

        Workshop updatedWorkshop = workshopRepository.save(workshop);
        return toResponse(updatedWorkshop);
    }

    @Override
    @Transactional
    public void cancelWorkshop(Long id) {
        Workshop workshop = workshopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop not found with id: " + id));

        workshop.setStatus(WorkshopStatus.CANCELLED);
        workshopRepository.save(workshop);
    }

    @Override
    public WorkshopResponse getWorkshopById(Long id) {
        Workshop workshop = workshopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop not found with id: " + id));

        return toResponse(workshop);
    }

    @Override
    public List<WorkshopResponse> getAllWorkshops() {
        return workshopRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<RegistrationResponse> getRegistrationsForWorkshop(Long workshopId) {
        if (!workshopRepository.existsById(workshopId)) {
            throw new ResourceNotFoundException("Workshop not found with id: " + workshopId);
        }

        return registrationRepository.findByWorkshopId(workshopId)
                .stream()
                .map(this::toRegistrationResponse)
                .toList();
    }

    private WorkshopResponse toResponse(Workshop workshop) {
        return new WorkshopResponse(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getDescription(),
                workshop.getLocation(),
                workshop.getStartDateTime(),
                workshop.getTotalSeats(),
                workshop.getSeatsRemaining(),
                workshop.getStatus()
        );
    }

    private RegistrationResponse toRegistrationResponse(Registration registration) {
        return new RegistrationResponse(
                registration.getId(),
                registration.getUser().getId(),
                registration.getUser().getName(),
                registration.getWorkshop().getId(),
                registration.getWorkshop().getTitle(),
                registration.getStatus(),
                registration.getCreatedAt(),
                registration.getCancelledAt()
        );
    }
}