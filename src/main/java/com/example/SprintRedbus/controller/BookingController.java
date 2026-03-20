package com.example.SprintRedbus.controller;

import com.example.SprintRedbus.entity.Booking;
import com.example.SprintRedbus.repository.BookingRepository;
import com.example.SprintRedbus.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public Booking book(@RequestBody Booking booking){
        return bookingService.createBooking(booking);
    }

    @DeleteMapping("/{id}")
    public Booking cancel(@PathVariable Long id){
        return bookingService.cancelBooking(id);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getBooking(@PathVariable Long userId){
        return bookingService.getUserBookings(userId);
    }

    @GetMapping("/all")
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
