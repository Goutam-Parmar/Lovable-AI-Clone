package com.goutam.project.Lovable_AI_Clone.dto.Subscription;

public record PlanLimitsResponse(   String planName,
                                    int maxTokensPerDay,
                                    int maxProjects,
                                    boolean unlimitedAi) {
}
