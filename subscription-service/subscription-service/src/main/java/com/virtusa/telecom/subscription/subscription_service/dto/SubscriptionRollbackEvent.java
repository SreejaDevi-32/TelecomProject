package com.virtusa.telecom.subscription.subscription_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionRollbackEvent {
	private Long subscriptionId;
    private String reason;
    private String sagaId;

}
