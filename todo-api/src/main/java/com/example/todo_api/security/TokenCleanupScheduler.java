package com.example.todo_api.security;

import com.example.todo_api.repository.RevokedTokenRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TokenCleanupScheduler {

    private static final Logger log = LoggerFactory.getLogger(TokenCleanupScheduler.class);

    private final RevokedTokenRepository revokedTokenRepository;

    public TokenCleanupScheduler(RevokedTokenRepository revokedTokenRepository) {
        this.revokedTokenRepository = revokedTokenRepository;
    }

    // Tumatakbo kada 1 oras (3,600,000 ms).
    // Tip para sa mabilisang test: palitan pansamantala ng fixedRate = 10000 (10 seconds).
    @Scheduled(fixedRate = 3600000)
    public void deleteExpiredTokens() {
        long deletedCount = revokedTokenRepository.deleteByExpiresAtBefore(Instant.now());
        if (deletedCount > 0) {
            log.info("Nabura ang {} expired revoked token(s).", deletedCount);
        }
    }
}
