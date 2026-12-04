package com.alpha.theaterservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ConfirmShowDto {

	@NotNull(message = "Show ID is required")
	@Positive(message = "Show ID must be greater than zero")
	private Long showId;

	@NotBlank(message = "Movie name is required")
	private String movieName;

	@NotBlank(message = "Theater name is required")
	private String theaterName;

	@NotNull(message = "Show date is required")
	@FutureOrPresent(message = "Show date cannot be in the past")
	private LocalDate showDate;

	@NotNull(message = "Show time is required")
	private LocalTime showTime;

	@NotBlank(message = "Language is required")
	private String language;

	@Min(value = 1, message = "Screen number must be at least 1")
	private int screenNo;

	@NotNull(message = "Selected seats are required")
	@NotEmpty(message = "Please select at least one seat")
	@Valid
	private List<SeatResponseDto> selectedSeats;

	@Min(value = 1, message = "Number of seats must be at least 1")
	private int numberOfSeats;

	@DecimalMin(value = "0.0", inclusive = false,
	        message = "Total ticket price must be greater than zero")
	private double totalTicketPrice;
    
 // Generate getters and setters
    
	public long getShowId() {
		return showId;
	}
	public void setShowId(long showId) {
		this.showId = showId;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public String getTheaterName() {
		return theaterName;
	}
	public void setTheaterName(String theaterName) {
		this.theaterName = theaterName;
	}
	public LocalDate getShowDate() {
		return showDate;
	}
	public void setShowDate(LocalDate showDate) {
		this.showDate = showDate;
	}
	public LocalTime getShowTime() {
		return showTime;
	}
	public void setShowTime(LocalTime showTime) {
		this.showTime = showTime;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public int getScreenNo() {
		return screenNo;
	}
	public void setScreenNo(int screenNo) {
		this.screenNo = screenNo;
	}
	public List<SeatResponseDto> getSelectedSeats() {
		return selectedSeats;
	}
	public void setSelectedSeats(List<SeatResponseDto> selectedSeats) {
		this.selectedSeats = selectedSeats;
	}
	public int getNumberOfSeats() {
		return numberOfSeats;
	}
	public void setNumberOfSeats(int numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}
	public double getTotalTicketPrice() {
		return totalTicketPrice;
	}
	public void setTotalTicketPrice(double totalTicketPrice) {
		this.totalTicketPrice = totalTicketPrice;
	}  
}