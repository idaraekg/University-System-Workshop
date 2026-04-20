package com.example.UniversityWorkshopSystem.dto.Response;

import com.example.UniversityWorkshopSystem.Model.WorkshopStatus;

import java.time.LocalDateTime;

public class WorkshopResponse {

    private Long id;
    private String title;
    private String description;
    private String location;
    private LocalDateTime startDateTime;
    private Integer totalSeats;
    private Integer seatsRemaining;
    private WorkshopStatus status;

    public WorkshopResponse() {
    }

    public WorkshopResponse(Long id, String title, String description, String location,
                            LocalDateTime startDateTime, Integer totalSeats,
                            Integer seatsRemaining, WorkshopStatus status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.startDateTime = startDateTime;
        this.totalSeats = totalSeats;
        this.seatsRemaining = seatsRemaining;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public Integer getSeatsRemaining() {
        return seatsRemaining;
    }

    public WorkshopStatus getStatus() {
        return status;
    }
}