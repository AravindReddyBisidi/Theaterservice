package com.alpha.theaterservice.dto;

import com.alpha.theaterservice.entity.Address;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class UpdateTheaterDto {

	 @NotBlank(message = "Theater name is required")
	    private String name;

	    @NotBlank(message = "Theater description is required")
	    private String description;

	    @NotBlank(message = "City is required")
	    private String city;

	    @Min(value = 6000000000L, message = "Contact number must be a 10-digit number starting from 6-9")
	    @Max(value = 9999999999L, message = "Contact number must contain exactly 10 digits")
	    private long contact;

	    @NotBlank(message = "Email ID is required")
	    @Email(message = "Please provide a valid email address")
	    private String mailid;

	    @Min(value = 1, message = "Total screens must be at least 1")
	    private int totalscreens;

	    @NotBlank(message = "Theater status is required")
	    @Pattern(
	        regexp = "ACTIVE|INACTIVE",
	        message = "Status must be ACTIVE or INACTIVE"
	    )
	    private String status;

	    @NotNull(message = "Address is required")
	    @Valid
	    private Address address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public long getContact() {
        return contact;
    }

    public void setContact(long contact) {
        this.contact = contact;
    }

    public String getMailid() {
        return mailid;
    }

    public void setMailid(String mailid) {
        this.mailid = mailid;
    }

    public int getTotalscreens() {
        return totalscreens;
    }

    public void setTotalscreens(int totalscreens) {
        this.totalscreens = totalscreens;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}