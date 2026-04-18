package com.incidents.authservice.controller;

import com.incidents.authservice.service.RuleEngine;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api")
public class RuleController {
    private final RuleEngine ruleEngine;
    public RuleController(RuleEngine ruleEngine) { this.ruleEngine = ruleEngine; }
    @PostMapping("/validate-rule")
    public Map<String, Object> validateRule(@RequestBody Map<String, String> body) {
        boolean result = ruleEngine.evaluateRule(body.getOrDefault("rule", "default"), body.getOrDefault("input", ""));
        return Map.of("valid", result);
    }
}
