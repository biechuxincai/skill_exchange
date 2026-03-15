package com.skill.exchange.scheduler;

import com.skill.exchange.service.MatchService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MatchScheduler {
    private final MatchService matchService;

    public MatchScheduler(MatchService matchService) {
        this.matchService = matchService;
    }

    @Scheduled(cron = "0 */10 * * * *")
    public void generateGroups() {
        matchService.generateCandidateGroups();
    }
}
