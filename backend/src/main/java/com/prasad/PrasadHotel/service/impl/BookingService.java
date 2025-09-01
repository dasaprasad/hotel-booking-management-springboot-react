package com.prasad.PrasadHotel.service.impl;

import com.prasad.PrasadHotel.dto.BookingDTO;
import com.prasad.PrasadHotel.dto.Response;
import com.prasad.PrasadHotel.entity.Booking;
import com.prasad.PrasadHotel.entity.Room;
import com.prasad.PrasadHotel.entity.User;
import com.prasad.PrasadHotel.exception.OurException;
import com.prasad.PrasadHotel.repo.BookingRepository;
import com.prasad.PrasadHotel.repo.RoomRepository;
import com.prasad.PrasadHotel.repo.UserRepository;
import com.prasad.PrasadHotel.service.interfac.IBookingService;
import com.prasad.PrasadHotel.service.interfac.IRoomService;
import com.prasad.PrasadHotel.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService implements IBookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private IRoomService service;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Response saveBooking(Long roomId, Long userId, Booking bookingRequest) {

        Response response = new Response();
        try {
            // Validate dates
            if (bookingRequest.getCheckOutDate().isBefore(bookingRequest.getCheckInDate())
                    || bookingRequest.getCheckOutDate().isEqual(bookingRequest.getCheckInDate())) {
                throw new IllegalArgumentException("Check-out date must come after check-in date");
            }

            // Fetch room and user
            Room room = roomRepository.findById(roomId)
                    .orElseThrow(() -> new OurException("Room not found"));
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new OurException("User not found"));

            // Check room availability
            List<Booking> existingBookings = room.getBookings();
            if (!roomIsAvailable(bookingRequest, existingBookings)) {
                throw new OurException("Room is not available for the selected date range");
            }

            // Set associations and save
            bookingRequest.setRoom(room);
            bookingRequest.setUser(user);
            String bookingConfirmationCode = Utils.generateRandomConfirmationCode(10);
            bookingRequest.setBookingConfirmationCode(bookingConfirmationCode);

            bookingRepository.save(bookingRequest);

            // Set success response
            response.setStatusCode(200);
            response.setMessage("Booking saved successfully");
            response.setBookingConfirmationCode(bookingConfirmationCode);

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred while saving the booking" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response findBookingByConfirmationCode(String confirmationCode) {
        Response response = new Response();
        try {
            Booking booking = bookingRepository.findByBookingConfirmationCode(confirmationCode)
                    .orElseThrow(() -> new OurException("Booking not Found"));
            BookingDTO bookingDTO = Utils.mapBookingEntityToBookingDTOPlusBookedRoom(booking,true);

            response.setStatusCode(200);
            response.setMessage("Find the Booking successfully");
            response.setBooking(bookingDTO);

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred while fetching the booking" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response getAllBookings() {
        Response response = new Response();
        try {
            // Get all bookings in descending order of ID
            List<Booking> bookingList = bookingRepository .findAll(Sort.by(Sort.Direction.DESC,"id"));
            List<BookingDTO> bookingDTOList = Utils.mapBookingListEntityToBookingListDTO(bookingList);

            response.setStatusCode(200);
            response.setMessage("Booking Fetched successfully");
            response.setBookingList(bookingDTOList);

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred while fetching the booking" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response cancelBooking(Long bookingId) {
        Response response = new Response();
        try {
            bookingRepository.findById(bookingId)
                    .orElseThrow(() -> new OurException("Booking does not exit"));
           bookingRepository.deleteById(bookingId);

            response.setStatusCode(200);
            response.setMessage("Booking Deleted successfully");

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error Occurred while Cancelling the booking" + e.getMessage());

        }
        return response;
    }

    private boolean roomIsAvailable(Booking bookingRequest, List<Booking> existingBookings) {
        return existingBookings.stream()
                .noneMatch(existingBooking ->
                        bookingRequest.getCheckInDate().equals(existingBooking.getCheckInDate())
                                || bookingRequest.getCheckOutDate().isBefore(existingBooking.getCheckOutDate())
                                && bookingRequest.getCheckInDate().isAfter(existingBooking.getCheckInDate())
                                || bookingRequest.getCheckInDate().isBefore(existingBooking.getCheckOutDate())
                                && bookingRequest.getCheckInDate().isBefore(existingBooking.getCheckInDate())
                                || (bookingRequest.getCheckInDate().isBefore(existingBooking.getCheckInDate())
                                && bookingRequest.getCheckOutDate().equals(existingBooking.getCheckOutDate()))
                                || bookingRequest.getCheckOutDate().equals(existingBooking.getCheckOutDate())
                                && bookingRequest.getCheckOutDate().isBefore(existingBooking.getCheckInDate())
                                || bookingRequest.getCheckOutDate().isAfter(existingBooking.getCheckOutDate())
                                && bookingRequest.getCheckOutDate().equals(existingBooking.getCheckOutDate())
                                || (bookingRequest.getCheckInDate().equals(existingBooking.getCheckOutDate())
                                && bookingRequest.getCheckOutDate().equals(existingBooking.getCheckInDate()))
                                || (bookingRequest.getCheckInDate().equals(existingBooking.getCheckOutDate())
                                && bookingRequest.getCheckOutDate().equals(bookingRequest.getCheckInDate()))
                );
    }

}
