package com.incidents.authservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.net.*;

/**
 * BUG: Creates new ClassLoader on every rule evaluation → Metaspace leak.
 * Each ClassLoader = new classes in Metaspace (never GC'd while referenced).
 * After 10K evaluations: OutOfMemoryError: Metaspace.
 */
@Service
public class RuleEngine {
    private static final Logger log = LoggerFactory.getLogger(RuleEngine.class);

    public boolean evaluateRule(String rule, String input) {
        try {
            // BUG: new ClassLoader on every call → Metaspace grows forever
            ClassLoader cl = new URLClassLoader(new URL[0], getClass().getClassLoader());
            // Simulate rule evaluation (ClassLoader holds Metaspace)
            Class.forName("java.lang.String", true, cl);
            return input.length() > 0;
        } catch (Exception e) {
            log.error("Rule evaluation failed", e);
            return false;
        }
    }
}
