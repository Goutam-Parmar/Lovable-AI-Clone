package com.goutam.project.Lovable_AI_Clone.Service;

import com.goutam.project.Lovable_AI_Clone.dto.Subscription.CheckoutRequest;
import com.goutam.project.Lovable_AI_Clone.dto.Subscription.CheckoutResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Subscription.PortalResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
