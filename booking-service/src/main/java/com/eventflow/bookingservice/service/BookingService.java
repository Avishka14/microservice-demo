package com.eventflow.bookingservice.service;

import com.eventflow.bookingservice.dto.BookingDTO;
import com.eventflow.bookingservice.model.Booking;
import com.eventflow.bookingservice.repo.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public String createBooking(BookingDTO bookingDTO){

        Booking newBooking = new Booking();
        newBooking.setEventName(bookingDTO.getEventName());
        newBooking.setBookingDate(bookingDTO.getBookingDate());
        newBooking.setUserMobile(bookingDTO.getUserMobile());
        bookingRepository.save(newBooking);
        return "Booking Success";

    }

    public String deleteAnBooking(Long id){
        Optional<Booking> booking = bookingRepository.findById(id);
        Booking ActualBooking = booking.get();
        bookingRepository.delete(ActualBooking);
        return "Delete Success";
    }

    public List<BookingDTO> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(booking -> BookingDTO.builder()
                        .id(booking.getId())
                        .eventName(booking.getEventName())
                        .bookingDate(booking.getBookingDate())
                        .userMobile(booking.getUserMobile())
                        .build())
                .toList();
    }



}
