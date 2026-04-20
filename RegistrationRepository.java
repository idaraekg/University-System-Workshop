package com.example.UniversityWorkshopSystem.Repository;

import com.example.UniversityWorkshopSystem.Model.Registration;
import com.example.UniversityWorkshopSystem.Model.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByUserIdAndWorkshopIdAndStatus(Long userId, Long workshopId, RegistrationStatus status);

    List<Registration> findByUserId(Long userId);

    List<Registration> findByWorkshopId(Long workshopId);

    Optional<Registration> findByIdAndUserId(Long registrationId, Long userId);
}
