package com.incidents.authservice.service;

import org.springframework.stereotype.Component;

/**
 * BUG: Regex with catastrophic backtracking for email validation.
 * Crafted input: "aaa...@" (25+ 'a') → 2^n combinations → 30 second hang.
 */
@Component
public class EmailValidator {
    // BUG: nested quantifier ([a-zA-Z0-9._%+-]+)+ → catastrophic backtracking
    private static final String EMAIL_REGEX = "^([a-zA-Z0-9._%+-]+)+@([a-zA-Z0-9.-]+)+\\.[a-zA-Z]{2,}$";

    public boolean isValid(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }
}
