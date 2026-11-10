package com.system.smartparking.booking.dto;

import com.system.smartparking.booking.entity.BookingStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class BookingResponse {
    private Long id;
    private Long userId;
    private Long parkingLotId;
    private Long parkingSlotId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BookingStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BookingResponse(Long id, Long userId, Long parkingLotId, Long parkingSlotId,
                          LocalDateTime startTime, LocalDateTime endTime,
                          BookingStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.parkingLotId = parkingLotId;
        this.parkingSlotId = parkingSlotId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}