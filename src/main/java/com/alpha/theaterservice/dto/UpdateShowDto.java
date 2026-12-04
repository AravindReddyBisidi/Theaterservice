package com.alpha.theaterservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateShowDto {

	 @Positive(message = "Show ID must be greater than zero")
	    private long id;

	    @NotNull(message = "Show date is required")
	    @FutureOrPresent(message = "Show date cannot be in the past")
	    private LocalDate showDate;

	    @NotNull(message = "Show time is required")
	    private LocalTime showTime;

	    @Min(value = 1, message = "Screen number must be at least 1")
	    private int screenno;
    
    
    

    public UpdateShowDto(long id, LocalDate showDate, LocalTime showTime, int screenno) {
    	super();
    	this.id = id;
    	this.showDate = showDate;
    	this.showTime = showTime;
    	this.screenno = screenno;
    }
   
    
    public UpdateShowDto() {
		super();
	}


	// Getters and Setters
	public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public int getScreenno() {
        return screenno;
    }

    public void setScreenno(int screenno) {
        this.screenno = screenno;
    }


	@Override
	public String toString() {
		return "UpdateShowDto [id=" + id + ", showDate=" + showDate + ", showTime=" + showTime + ", screenno="
				+ screenno + "]";
	}
    
    
}