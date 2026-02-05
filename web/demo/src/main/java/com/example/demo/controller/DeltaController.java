package com.example.demo.controller;

import com.example.demo.model.Delta;
import com.example.demo.service.DeltaService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/delta")
public class DeltaController {

    private final DeltaService deltaService;

    public DeltaController(DeltaService deltaService) {
        this.deltaService = deltaService;
    }

    @GetMapping
    public List<Delta> getAllFlights() {
        return deltaService.findAll();
    }
}
