package com.prasad.PrasadHotel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "bookings")

public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "check in date required")
    private LocalDate checkInDate;
    @NotNull(message = "check out date must be required")
    private LocalDate checkOutDate;

    @Min(value = 1, message = "Adults must not be less than 1")
    private int numOfAdults;
    @Min(value = 0, message = "Children must not be less than 0")
    private int numOfChildren;
    private int totalNumOfGuests;
    private String bookingConfirmationCode;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private Room room;

    public void calculateTotalNoOfGuests() {
        this.totalNumOfGuests = this.numOfAdults + this.numOfChildren;
    }


    public void setNumOfAdults(@Min(value = 1, message = "Adults must not be less than 1") int numOfAdults) {
        this.numOfAdults = numOfAdults;
        calculateTotalNoOfGuests();
    }

    public void setNumOfChildren(@Min(value = 0, message = "Children must not be less than 0") int numOfChildren) {
        this.numOfChildren = numOfChildren;
        calculateTotalNoOfGuests();
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", numOfAdults=" + numOfAdults +
                ", numOfChildren=" + numOfChildren +
                ", totalNumOfGuests=" + totalNumOfGuests +
                ", bookingConfirmationCode='" + bookingConfirmationCode + '\'' +
                '}';
    }

    public @NotNull(message = "check in date required") LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(@NotNull(message = "check in date required") LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public @NotNull(message = "check out date must be required") LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(@NotNull(message = "check out date must be required") LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public void setBookingConfirmationCode(String bookingConfirmationCode) {
        this.bookingConfirmationCode = bookingConfirmationCode;
    }

    public String getBookingConfirmationCode() {
        return bookingConfirmationCode;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Min(value = 1, message = "Adults must not be less than 1")
    public int getNumOfAdults() {
        return numOfAdults;
    }

    @Min(value = 0, message = "Children must not be less than 0")
    public int getNumOfChildren() {
        return numOfChildren;
    }

    public int getTotalNumOfGuests() {
        return totalNumOfGuests;
    }

    public void setTotalNumOfGuests(int totalNumOfGuests) {
        this.totalNumOfGuests = totalNumOfGuests;
    }
}
