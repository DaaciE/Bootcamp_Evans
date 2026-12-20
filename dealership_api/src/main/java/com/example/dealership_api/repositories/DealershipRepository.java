package com.example.dealership_api.repositories;

import com.example.dealership_api.entities.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealershipRepository extends JpaRepository<Dealership, Integer> {
}
