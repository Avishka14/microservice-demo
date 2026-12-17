package com.eventflow.bookingservice.service;

import com.eventflow.bookingservice.common.BookingResponse;
import com.eventflow.bookingservice.common.ErrorBookingResponse;
import com.eventflow.bookingservice.common.SuccessBookingResponse;
import com.eventflow.bookingservice.dto.BookingDTO;
import com.eventflow.bookingservice.model.Booking;
import com.eventflow.bookingservice.repo.BookingRepository;
import com.eventflow.eventmicroservice.dto.EventDTO;
import com.eventflow.userservice.dto.UserDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final WebClient webClient;

    public BookingService(BookingRepository bookingRepository, WebClient webClient) {
        this.bookingRepository = bookingRepository;
        this.webClient = webClient;
    }

    public BookingResponse createBooking(BookingDTO bookingDTO){

        Long userId = bookingDTO.getUserMobile();
        Long eventId = bookingDTO.getEventId();

        try{

          UserDTO userResponse =  webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .scheme("http")
                            .host("localhost")
                            .port(8083)
                            .path("/api/user/validate")
                            .queryParam("mobile", userId)
                            .build())
                    .retrieve()
                    .bodyToMono(UserDTO.class)
                    .block();

          EventDTO eventResponse = webClient.get()
                  .uri(uriBuilder -> uriBuilder
                          .scheme("http")
                          .host("localhost")
                          .port(8081)
                          .path("/api/event/validate")
                          .queryParam("id", eventId)
                          .build())
                  .retrieve()
                  .bodyToMono(EventDTO.class)
                  .block();



          if(userResponse != null && eventResponse != null){
              Booking newBooking = new Booking();
              newBooking.setEventId(bookingDTO.getEventId());
              newBooking.setBookingDate(bookingDTO.getBookingDate());
              newBooking.setUserMobile(bookingDTO.getUserMobile());
              bookingRepository.save(newBooking);
              return new SuccessBookingResponse(newBooking);
          }else{
              return new ErrorBookingResponse("Booking failed");
          }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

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
                        .eventId(booking.getEventId())
                        .bookingDate(booking.getBookingDate())
                        .userMobile(booking.getUserMobile())
                        .build())
                .toList();
    }



}
