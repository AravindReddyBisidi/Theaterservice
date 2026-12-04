package com.alpha.theaterservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class SeatLayoutDto {

	 @Positive(message = "Seat ID must be greater than zero")
	    private int seatId;

	    @NotBlank(message = "Seat number is required")
	    private String seatNo;

	    @NotBlank(message = "Seat category is required")
	    private String category;

	    @DecimalMin(value = "0.0", message = "Seat price cannot be negative")
	    private double price;

	    @NotBlank(message = "Seat status is required")
	    private String status;
    
 // Generate getters and setters
    
	public int getSeatId() {
		return seatId;
	}
	public void setSeatId(int seatId) {
		this.seatId = seatId;
	}
	public String getSeatNo() {
		return seatNo;
	}
	public void setSeatNo(String seatNo) {
		this.seatNo = seatNo;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

    
    
    
    
}
