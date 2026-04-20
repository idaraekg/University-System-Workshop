package com.example.UniversityWorkshopSystem.Repository;

import com.example.UniversityWorkshopSystem.Model.Workshop;
import com.example.UniversityWorkshopSystem.Model.WorkshopStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {

    List<Workshop> findByStatus(WorkshopStatus status);
}