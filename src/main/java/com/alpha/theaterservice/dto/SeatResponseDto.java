package com.alpha.theaterservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class SeatResponseDto {

	 @Positive(message = "Seat ID must be greater than zero")
	    private long id;

	    @NotBlank(message = "Seat number is required")
	    private String seatno;

	    @NotBlank(message = "Seat category is required")
	    @Pattern(
	        regexp = "SILVER|GOLD|PLATINUM",
	        message = "Category must be SILVER, GOLD, or PLATINUM"
	    )
	    private String category;

	    @NotBlank(message = "Seat status is required")
	    @Pattern(
	        regexp = "AVAILABLE|BOOKED|LOCKED",
	        message = "Status must be AVAILABLE, BOOKED, or LOCKED")
	    private String status;

	    @DecimalMin(value = "0.0", message = "Price cannot be negative")
	    private double price;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getSeatno() {
        return seatno;
    }

    public void setSeatno(String seatno) {
        this.seatno = seatno;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}