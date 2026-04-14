package com.example.registration.repository;


import com.example.registration.model.CountryData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<CountryData, Long> {
}
