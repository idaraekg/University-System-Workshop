package com.example.UniversityWorkshopSystem.Service;

import com.example.UniversityWorkshopSystem.Exception.DuplicateRegistrationException;
import com.example.UniversityWorkshopSystem.Exception.ResourceNotFoundException;
import com.example.UniversityWorkshopSystem.Model.Registration;
import com.example.UniversityWorkshopSystem.Model.RegistrationStatus;
import com.example.UniversityWorkshopSystem.Model.User;
import com.example.UniversityWorkshopSystem.Model.Workshop;
import com.example.UniversityWorkshopSystem.Model.WorkshopStatus;
import com.example.UniversityWorkshopSystem.Repository.RegistrationRepository;
import com.example.UniversityWorkshopSystem.Repository.UserRepository;
import com.example.UniversityWorkshopSystem.Repository.WorkshopRepository;
import com.example.UniversityWorkshopSystem.dto.Response.RegistrationResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final WorkshopRepository workshopRepository;

    public RegistrationServiceImpl(RegistrationRepository registrationRepository,
                                   UserRepository userRepository,
                                   WorkshopRepository workshopRepository) {
        this.registrationRepository = registrationRepository;
        this.userRepository = userRepository;
        this.workshopRepository = workshopRepository;
    }

    @Override
    @Transactional
    public RegistrationResponse registerForWorkshop(Long workshopId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop not found with id: " + workshopId));

        if (workshop.getStatus() == WorkshopStatus.CANCELLED) {
            throw new RuntimeException("Cannot register for a cancelled workshop");
        }

        if (workshop.getStartDateTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot register for a workshop that is already in the past");
        }

        if (workshop.getSeatsRemaining() == 0) {
            throw new RuntimeException("Registration failed because the workshop is sold out");
        }

        if (registrationRepository.existsByUserIdAndWorkshopIdAndStatus(
                user.getId(), workshopId, RegistrationStatus.ACTIVE)) {
            throw new DuplicateRegistrationException("User is already registered for this workshop");
        }

        Registration registration = new Registration();
        registration.setUser(user);
        registration.setWorkshop(workshop);
        registration.setStatus(RegistrationStatus.ACTIVE);
        registration.setCreatedAt(LocalDateTime.now());
        registration.setCancelledAt(null);

        workshop.setSeatsRemaining(workshop.getSeatsRemaining() - 1);

        Registration savedRegistration = registrationRepository.save(registration);
        workshopRepository.save(workshop);

        return toResponse(savedRegistration);
    }

    @Override
    @Transactional
    public void cancelRegistration(Long registrationId, String userEmail, boolean isAdmin) {
        Registration registration;

        if (isAdmin) {
            registration = registrationRepository.findById(registrationId)
                    .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id: " + registrationId));
        } else {
            User user = userRepository.findByEmail(userEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

            registration = registrationRepository.findByIdAndUserId(registrationId, user.getId())
                    .orElseThrow(() -> new RuntimeException("You are not allowed to cancel this registration"));
        }

        if (registration.getStatus() == RegistrationStatus.CANCELLED) {
            throw new RuntimeException("Registration is already cancelled");
        }

        if (!registration.getWorkshop().getStartDateTime().isAfter(LocalDateTime.now())) {
            throw new RuntimeException("Cannot cancel registration because the workshop has already started");
        }

        registration.setStatus(RegistrationStatus.CANCELLED);
        registration.setCancelledAt(LocalDateTime.now());

        Workshop workshop = registration.getWorkshop();
        workshop.setSeatsRemaining(workshop.getSeatsRemaining() + 1);

        registrationRepository.save(registration);
        workshopRepository.save(workshop);
    }

    @Override
    public List<RegistrationResponse> getMyRegistrations(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        return registrationRepository.findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public RegistrationResponse getRegistrationById(Long id) {
        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id: " + id));

        return toResponse(registration);
    }

    @Override
    public List<RegistrationResponse> getAllRegistrations() {
        return registrationRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private RegistrationResponse toResponse(Registration registration) {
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