package com.fraud.app.simulation.controller;

import com.fraud.app.simulation.service.TransactionGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/simulation")
@RequiredArgsConstructor
public class SimulationController {

    private final TransactionGenerator generator;

    @PostMapping("/start")
    public String start() {
        generator.start();
        return "Simulation Started";
    }

    @PostMapping("/stop")
    public String stop() {
        generator.stop();
        return "Simulation Stopped";
    }
}
