package com.teja.controller;

import com.teja.service.AttackSimulationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulation")
@CrossOrigin(origins = "*")
public class SimulationController {

    @Autowired
    private AttackSimulationService simulationService;

    // ▶ START simulation
    @PostMapping("/start")
    public String start() {
        simulationService.startSimulation();
        return "Simulation Started";
    }

    // ⏹ STOP simulation
    @PostMapping("/stop")
    public String stop() {
        simulationService.stopSimulation();
        return "Simulation Stopped";
    }

    // 🔍 CHECK status
    @GetMapping("/status")
    public String status() {
        return simulationService.isRunning() ? "RUNNING" : "STOPPED";
    }
}