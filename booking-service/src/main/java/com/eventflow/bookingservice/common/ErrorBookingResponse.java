package com.eventflow.bookingservice.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorBookingResponse implements BookingResponse{
    private final String errorMessage;
}
