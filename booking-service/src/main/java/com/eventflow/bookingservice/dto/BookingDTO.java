package com.eventflow.bookingservice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingDTO {
    private Long id;
    private LocalDateTime bookingDate;
    private String eventName;
    private Long userMobile;
}
