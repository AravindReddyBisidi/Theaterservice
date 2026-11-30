package com.alpha.theaterservice.dto;

import java.util.List;

public class BookSeatsRequestDto {

	private long theaterid;
    private long customerId;
    private long showId;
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