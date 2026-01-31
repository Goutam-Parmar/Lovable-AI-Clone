package com.goutam.project.Lovable_AI_Clone.Service;

import com.goutam.project.Lovable_AI_Clone.dto.Subscription.PlanLimitsResponse;
import com.goutam.project.Lovable_AI_Clone.dto.Subscription.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
