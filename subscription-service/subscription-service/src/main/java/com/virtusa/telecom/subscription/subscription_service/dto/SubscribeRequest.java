package com.virtusa.telecom.subscription.subscription_service.dto;

import java.util.UUID;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubscribeRequest {
	
	@NotNull
	private UUID userId;
	
	@NotNull
	private UUID planId;
	
	@Email
	private String email;
	
	@NotBlank
	private String phoneNumber;

}
