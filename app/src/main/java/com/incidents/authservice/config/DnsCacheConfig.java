package com.incidents.authservice.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;
import java.security.Security;

/**
 * BUG: Sets DNS cache TTL to forever (-1).
 * If Redis moves to new IP (K8s pod restart, failover) → JVM still connects to old IP → timeout.
 * Symptom: "Connection refused" or timeout to Redis after infrastructure change.
 */
@Configuration
public class DnsCacheConfig {
    private static final Logger log = LoggerFactory.getLogger(DnsCacheConfig.class);

    @PostConstruct
    public void configureDns() {
        // BUG: cache DNS forever → stale IP if service moves
        Security.setProperty("networkaddress.cache.ttl", "-1");
        log.info("DNS cache TTL set to FOREVER (BUG: will cache stale IPs)");
        // Should be: "30" (30 seconds) for cloud/K8s environments
    }
}
