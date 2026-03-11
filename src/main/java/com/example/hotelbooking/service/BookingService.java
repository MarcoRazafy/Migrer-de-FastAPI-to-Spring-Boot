package com.example.hotelbooking.service;

import com.example.hotelbooking.exception.InvalidRoomNumberException;
import com.example.hotelbooking.exception.RoomAlreadyBookedException;
import com.example.hotelbooking.model.Booking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> addBooking(Booking booking) {
        validateRoomNumber(booking.getRoomNumber());
        checkRoomAvailability(booking);

        bookings.add(booking);
        return bookings;
    }

    private void validateRoomNumber(Integer roomNumber) {
        if (roomNumber == null || roomNumber < 1 || roomNumber > 9) {
            throw new InvalidRoomNumberException(
                    "Les numéros de chambres sont compris entre 1 et 9 uniquement."
            );
        }
    }

    private void checkRoomAvailability(Booking booking) {
        for (Booking existingBooking : bookings) {
            boolean sameRoom = existingBooking.getRoomNumber().equals(booking.getRoomNumber());
            boolean sameDate = existingBooking.getBookingDate().equals(booking.getBookingDate());

            if (sameRoom && sameDate) {
                throw new RoomAlreadyBookedException(
                        "La chambre " + booking.getRoomNumber() +
                                " n'est plus disponible pour la date " + booking.getBookingDate() + "."
                );
            }
        }
    }
}