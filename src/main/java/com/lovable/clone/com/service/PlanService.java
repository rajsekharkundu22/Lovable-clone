package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService {
    List<PlanResponse> getAllActivePlans();
}
