package com.teja.service;

import com.teja.model.Threat;
import org.springframework.stereotype.Service;

@Service
public class ThreatResponseService {

    public String respondToThreat(Threat threat, String analysisResult) {

        String action = "";

        if (analysisResult.equals("HIGH_RISK_ATTACK")) {
            action = "BLOCK_IP";
            System.out.println("🚫 Blocking IP: " + threat.getSourceIp());
        }

        else if (analysisResult.equals("CRITICAL_ALERT")) {
            action = "ISOLATE_SYSTEM";
            System.out.println("⚠️ Isolating affected system for IP: " + threat.getSourceIp());
        }

        else {
            action = "ALLOW";
            System.out.println("✅ Normal activity, no action needed");
        }

        return action;
    }
}