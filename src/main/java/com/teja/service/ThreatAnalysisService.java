package com.teja.service;

import com.teja.model.Threat;
import org.springframework.stereotype.Service;

@Service
public class ThreatAnalysisService {

    public String analyzeThreat(Threat threat) {

        // Simple Rule-Based Detection
        if (threat.getType().equalsIgnoreCase("BRUTE_FORCE")) {
            return "HIGH_RISK_ATTACK";
        }

        if (threat.getSeverity().equalsIgnoreCase("HIGH")) {
            return "CRITICAL_ALERT";
        }

        return "NORMAL";
    }
}