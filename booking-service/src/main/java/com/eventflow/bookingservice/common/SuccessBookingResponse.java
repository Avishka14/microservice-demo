package com.eventflow.bookingservice.common;

import com.eventflow.bookingservice.dto.BookingDTO;
import com.eventflow.bookingservice.model.Booking;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SuccessBookingResponse implements BookingResponse{
    private final Booking booking;

}
