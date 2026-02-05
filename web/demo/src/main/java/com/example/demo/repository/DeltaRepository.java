package com.example.demo.repository;

import com.example.demo.model.Delta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeltaRepository extends JpaRepository<Delta, Long> {
}
