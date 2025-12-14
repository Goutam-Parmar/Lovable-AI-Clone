package com.goutam.project.Lovable_AI_Clone.Service;

import com.goutam.project.Lovable_AI_Clone.dto.Subscription.PlanResponse;

import java.util.List;

public interface PlanService {

    List<PlanResponse> getAllActivePlans();
}
