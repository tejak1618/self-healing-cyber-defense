package com.teja.controller;

import com.teja.model.Threat;
import com.teja.repository.ThreatRepository;
import com.teja.service.ThreatAnalysisService;
import com.teja.service.ThreatResponseService;
import com.teja.service.SelfHealingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/threats")
@CrossOrigin(origins = "*")
public class ThreatController {

    @Autowired
    private ThreatRepository threatRepository;

    @Autowired
    private ThreatAnalysisService analysisService;

    @Autowired
    private ThreatResponseService responseService;

    @Autowired
    private SelfHealingService healingService;

    // ✅ GET all threats
    @GetMapping
    public List<Threat> getAllThreats() {
        return threatRepository.findAll();
    }

    // ✅ GET by ID
    @GetMapping("/{id}")
    public Threat getThreatById(@PathVariable Long id) {
        Optional<Threat> threat = threatRepository.findById(id);
        return threat.orElse(null);
    }

    // 🔥 POST → Analyze → Respond → Heal → Save
    @PostMapping
    public Threat createThreat(@RequestBody Threat threat) {

        // 🔍 Step 1: Analyze
        String analysisResult = analysisService.analyzeThreat(threat);

        // ⚡ Step 2: Respond
        String action = responseService.respondToThreat(threat, analysisResult);

        // 🩹 Step 3: Heal system
        String healingResult = healingService.healSystem(threat, action);

        // 🧠 Step 4: Update status
        if ("BLOCK_IP".equals(action)) {
            threat.setStatus("MITIGATED");
        } else if ("ISOLATE_SYSTEM".equals(action)) {
            threat.setStatus("UNDER_INVESTIGATION");
        } else {
            threat.setStatus("SAFE");
        }

        // 🕒 Timestamp
        if (threat.getTimestamp() == null) {
            threat.setTimestamp(java.time.LocalDateTime.now());
        }

        // 📊 Logs (for demo)
        System.out.println("========== SELF-HEALING SYSTEM ==========");
        System.out.println("Threat Type: " + threat.getType());
        System.out.println("IP: " + threat.getSourceIp());
        System.out.println("Analysis: " + analysisResult);
        System.out.println("Action: " + action);
        System.out.println("Healing: " + healingResult);
        System.out.println("Final Status: " + threat.getStatus());
        System.out.println("=========================================");

        return threatRepository.save(threat);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteThreat(@PathVariable Long id) {
        threatRepository.deleteById(id);
        return "Threat deleted successfully";
    }

    // 🔍 NEW API → View blocked IPs (VERY COOL FOR DEMO)
    @GetMapping("/blocked-ips")
    public Object getBlockedIps() {
        return healingService.getBlockedIps();
    }
}