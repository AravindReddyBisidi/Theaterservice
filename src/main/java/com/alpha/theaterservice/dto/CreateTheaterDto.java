package com.alpha.theaterservice.dto;

//import org.hibernate.validator.constraints.Length;

import com.alpha.theaterservice.entity.Address;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.Pattern;

public class CreateTheaterDto {
	@NotNull(message = "theater is should be required")
    private String name;
    @NotNull
    private String description;
    @NotNull(message = "Contact number is required")
    @Min(value = 6000000000L, message = "Contact number must start with 6-9 and contain 10 digits")
    @Max(value = 9999999999L, message = "Contact number must contain 10 digits")
    private long contact; 
    private String city;
@Email(message = "@gmail.com is missing")
    private String mail;
@NotNull
    private int totalScreen;
@NotNull
    private Address address;

	public CreateTheaterDto(String name, String description, long contact, String city, String mail, int totalScreen,
			Address address) {
		super();
		this.name = name;
		this.description = description;
		this.contact = contact;
		this.city = city;
		this.mail = mail;
		this.totalScreen = totalScreen;
		this.address = address;
	}

	public CreateTheaterDto() {
		super();
	}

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

	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public int getTotalScreen() {
		return totalScreen;
	}

	public void setTotalScreen(int totalScreen) {
		this.totalScreen = totalScreen;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "CreateTheaterDto [name=" + name + ", description=" + description + ", contact=" + contact + ", city="
				+ city + ", mail=" + mail + ", totalScreen=" + totalScreen + ", address=" + address + "]";
	}

    
}