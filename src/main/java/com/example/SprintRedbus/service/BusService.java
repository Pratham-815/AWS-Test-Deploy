package com.example.SprintRedbus.service;

import com.example.SprintRedbus.entity.Bus;
import com.example.SprintRedbus.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    public List<Bus> findBuses(String source, String destination){
        return busRepository.findBySourceAndDestination(source, destination);
    }
}
