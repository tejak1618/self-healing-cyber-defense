package com.teja.service;

import com.teja.model.Threat;
import com.teja.repository.ThreatRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AttackSimulationService {

    @Autowired
    private ThreatRepository threatRepository;

    @Autowired
    private ThreatAnalysisService analysisService;

    @Autowired
    private ThreatResponseService responseService;

    @Autowired
    private SelfHealingService healingService;

    private Random random = new Random();

    private String[] attackTypes = {"BRUTE_FORCE", "SQL_INJECTION", "XSS", "MALWARE"};
    private String[] severities = {"LOW", "MEDIUM", "HIGH"};

    // 🔥 CONTROL FLAG
    private boolean simulationRunning = false;

    // 🔁 RUNS EVERY 10 SECONDS
    @Scheduled(fixedRate = 10000)
    public void simulateAttack() {

        if (!simulationRunning) {
            return; // ❌ Do nothing if stopped
        }

        Threat threat = new Threat();

        threat.setType(attackTypes[random.nextInt(attackTypes.length)]);
        threat.setSourceIp("192.168.1." + random.nextInt(255));
        threat.setSeverity(severities[random.nextInt(severities.length)]);
        threat.setStatus("DETECTED");
        threat.setDescription("Simulated cyber attack");
        threat.setTimestamp(LocalDateTime.now());

        // 🔍 ANALYZE
        String analysis = analysisService.analyzeThreat(threat);

        // ⚡ RESPOND
        String action = responseService.respondToThreat(threat, analysis);

        // 🩹 HEAL
        String healing = healingService.healSystem(threat, action);

        // 🧠 FINAL STATUS
        if ("BLOCK_IP".equals(action)) {
            threat.setStatus("MITIGATED");
        } else if ("ISOLATE_SYSTEM".equals(action)) {
            threat.setStatus("UNDER_INVESTIGATION");
        } else {
            threat.setStatus("SAFE");
        }

        threatRepository.save(threat);

        System.out.println("🚨 AUTO ATTACK GENERATED");
        System.out.println("Simulation Running: " + simulationRunning);
    }

    // ▶ START
    public void startSimulation() {
        simulationRunning = true;
        System.out.println("✅ Simulation STARTED");
    }

    // ⏹ STOP
    public void stopSimulation() {
        simulationRunning = false;
        System.out.println("⛔ Simulation STOPPED");
    }

    // 🔍 STATUS
    public boolean isRunning() {
        return simulationRunning;
    }
}