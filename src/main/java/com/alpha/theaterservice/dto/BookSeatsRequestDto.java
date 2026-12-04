package com.alpha.theaterservice.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookSeatsRequestDto {
	 @Positive(message = "Theater ID must be greater than zero")
	private long theaterid;
	 @Positive(message = "Customer ID must be greater than zero")
    private long customerId;
	 @Positive(message = "Show ID must be greater than zero")
    private long showId;
	 @NotNull(message = "Seat IDs are required")
	    @NotEmpty(message = "Please select at least one seat")
    private List<Integer> seatIds;
    
    
    

    public long getTheaterid() {
		return theaterid;
	}

	public void setTheaterid(long theaterid) {
		this.theaterid = theaterid;
	}

	public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public long getShowId() {
        return showId;
    }

    public void setShowId(long showId) {
        this.showId = showId;
    }

    public List<Integer> getSeatIds() {
        return seatIds;
    }

    public void setSeatIds(List<Integer> seatIds) {
        this.seatIds = seatIds;
    }
}