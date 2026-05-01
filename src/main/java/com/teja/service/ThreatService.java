package com.teja.service;

import com.teja.model.Threat;
import com.teja.repository.ThreatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ThreatService {

    @Autowired
    private ThreatRepository threatRepository;

    // GET all threats
    public List<Threat> getAllThreats() {
        return threatRepository.findAll();
    }

    // SAVE threat (THIS FIXES YOUR ERROR)
    public Threat saveThreat(Threat threat) {

    // Always set timestamp
    threat.setTimestamp(LocalDateTime.now());

    // 🔥 AUTO MITIGATION LOGIC
    if ("HIGH".equalsIgnoreCase(threat.getSeverity()) ||
        "CRITICAL".equalsIgnoreCase(threat.getSeverity())) {

        threat.setStatus("MITIGATED");  // FORCE CHANGE
        System.out.println("🚫 Threat mitigated for IP: " + threat.getSourceIp());
    } else {
        threat.setStatus("DETECTED");
    }

    return threatRepository.save(threat);
}
    
}