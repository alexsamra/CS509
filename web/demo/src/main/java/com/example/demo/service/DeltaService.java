package com.example.demo.service;

import com.example.demo.model.Delta;
import com.example.demo.repository.DeltaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DeltaService {

    private final DeltaRepository deltaRepository;

    public DeltaService(DeltaRepository deltaRepository) {
        this.deltaRepository = deltaRepository;
    }

    public List<Delta> findAll() {
        return deltaRepository.findAll();
    }
}
