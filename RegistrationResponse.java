package com.example.UniversityWorkshopSystem.dto.Response;

import com.example.UniversityWorkshopSystem.Model.RegistrationStatus;

import java.time.LocalDateTime;

public class RegistrationResponse {

    private Long id;
    private Long userId;
    private String userName;
    private Long workshopId;
    private String workshopTitle;
    private RegistrationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime cancelledAt;

    public RegistrationResponse() {
    }

    public RegistrationResponse(Long id, Long userId, String userName,
                                Long workshopId, String workshopTitle,
                                RegistrationStatus status,
                                LocalDateTime createdAt, LocalDateTime cancelledAt) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.workshopId = workshopId;
        this.workshopTitle = workshopTitle;
        this.status = status;
        this.createdAt = createdAt;
        this.cancelledAt = cancelledAt;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public Long getWorkshopId() {
        return workshopId;
    }

    public String getWorkshopTitle() {
        return workshopTitle;
    }

    public RegistrationStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getCancelledAt() {
        return cancelledAt;
    }
}