package com.prasad.PrasadHotel.service.interfac;

import com.prasad.PrasadHotel.dto.Response;
import com.prasad.PrasadHotel.entity.Booking;

public interface IBookingService {


    // Create and save a booking for a specific room and user
    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    // Retrieve booking details by confirmation code
    Response findBookingByConfirmationCode(String confirmationCode);

    // Get all bookings
    Response getAllBookings();

    // Cancel a booking by its ID
    Response cancelBooking(Long bookingId);
}
