package com.example.registration.service.Impl;

import com.example.registration.model.CountryData;
import com.example.registration.repository.CountryRepository;
import com.example.registration.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryServiceImpl implements CountryService {

    @Autowired
     private  CountryRepository countryRepository;



    @Override
    public List<CountryData> getAllCountries() {
        return countryRepository.findAll();
    }
}