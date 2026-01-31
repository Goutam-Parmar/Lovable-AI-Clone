package com.goutam.project.Lovable_AI_Clone.dto.Subscription;

public record UsageTodayResponse( int tokensUsed,
                                  int tokensLimit,
                                  int previewsRunning,
                                  int previewsLimit) {
}
