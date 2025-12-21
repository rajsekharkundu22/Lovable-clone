package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.subscription.CheckoutRequest;
import com.lovable.clone.com.dto.subscription.CheckoutResponse;
import com.lovable.clone.com.dto.subscription.PortalResponse;
import com.lovable.clone.com.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
