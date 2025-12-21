package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.subscription.PlanLimitsResponse;
import com.lovable.clone.com.dto.subscription.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
