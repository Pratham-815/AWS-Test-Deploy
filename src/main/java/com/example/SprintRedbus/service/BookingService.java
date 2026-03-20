package com.example.SprintRedbus.service;

import com.example.SprintRedbus.entity.Booking;
import com.example.SprintRedbus.entity.Bus;
import com.example.SprintRedbus.entity.Passenger;
import com.example.SprintRedbus.entity.User;
import com.example.SprintRedbus.repository.BookingRepository;
import com.example.SprintRedbus.repository.BusRepository;
import com.example.SprintRedbus.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private UserRepository userRepository;

    public Booking createBooking(Booking booking) {

        User user = userRepository.findById(booking.getUser().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Bus bus = busRepository.findById(booking.getBus().getId())
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        int seatsRequested = booking.getPassengers().size();

        if (bus.getAvailableSeats() < seatsRequested) {
            throw new RuntimeException("Seats not available");
        }

        booking.setUser(user);
        booking.setBus(bus);

        booking.setStatus("BOOKED");
        booking.setLocalDate(LocalDate.now());

        // link passengers
        for (Passenger p : booking.getPassengers()) {
            p.setBooking(booking);
        }

        booking.setSeatsBooked(seatsRequested); // ← NEW LINE

        // reduce seats
        bus.setAvailableSeats(bus.getAvailableSeats() - seatsRequested);

        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus().equals("CANCELLED")) {
            throw new RuntimeException("Already cancelled");
        }

        Bus bus = booking.getBus();

        // restore only the original seats booked
        bus.setAvailableSeats(bus.getAvailableSeats() + booking.getSeatsBooked());

        booking.setStatus("CANCELLED");

        return bookingRepository.save(booking);
    }

    public List<Booking> getUserBookings(Long userId){
        return bookingRepository.findByUserId(userId);
    }
}
