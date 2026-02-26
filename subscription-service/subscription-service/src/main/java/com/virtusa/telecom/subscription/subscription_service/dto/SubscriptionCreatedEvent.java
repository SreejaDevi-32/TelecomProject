package com.virtusa.telecom.subscription.subscription_service.dto;

import java.util.UUID;

import com.virtusa.telecom.subscription.subscription_service.entity.Subscription;

public record SubscriptionCreatedEvent(
		Subscription subscription,
		String email,
		String phone,
		String planName,
		String sagaId
		) {

}
