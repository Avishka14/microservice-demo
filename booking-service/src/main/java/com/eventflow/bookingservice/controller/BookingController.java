package com.eventflow.bookingservice.controller;

import com.eventflow.bookingservice.common.BookingResponse;
import com.eventflow.bookingservice.dto.BookingDTO;
import com.eventflow.bookingservice.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/booking")
public class BookingController {


    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<BookingDTO>> getAllBookings(){
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @PostMapping("/create")
    public ResponseEntity<BookingResponse> createBooking(
            @RequestBody BookingDTO bookingDTO) {

        BookingResponse createdEvent = bookingService.createBooking(bookingDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdEvent);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteBooking(
            @RequestParam Long id) {

        String createdEvent = bookingService.deleteAnBooking(id);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdEvent);
    }



}
