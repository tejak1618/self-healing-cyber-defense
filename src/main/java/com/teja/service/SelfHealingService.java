package com.teja.service;

import com.teja.model.Threat;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class SelfHealingService {

    // 🛡️ Simulated blocklist (acts like firewall)
    private Set<String> blockedIps = new HashSet<>();

    public String healSystem(Threat threat, String action) {

        String healingResult = "";

        if ("BLOCK_IP".equals(action)) {
            blockedIps.add(threat.getSourceIp());
            healingResult = "IP_BLOCKED_AND_SYSTEM_SECURED";
            System.out.println("🛡️ IP added to blocklist: " + threat.getSourceIp());
        }

        else if ("ISOLATE_SYSTEM".equals(action)) {
            healingResult = "SYSTEM_ISOLATED_AND_RESET";
            System.out.println("🔧 System isolated and security reset triggered");
        }

        else {
            healingResult = "NO_HEALING_REQUIRED";
            System.out.println("✅ No healing required");
        }

        return healingResult;
    }

    // 🔍 For checking blocked IPs (useful for demo)
    public Set<String> getBlockedIps() {
        return blockedIps;
    }
}