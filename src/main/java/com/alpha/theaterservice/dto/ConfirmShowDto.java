package com.alpha.theaterservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ConfirmShowDto {

    private long showId;
    private String movieName;
    private String theaterName;
    private LocalDate showDate;
    private LocalTime showTime;
    private String language;
    private int screenNo;
    
    private List<SeatResponseDto> selectedSeats;
    private int numberOfSeats;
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