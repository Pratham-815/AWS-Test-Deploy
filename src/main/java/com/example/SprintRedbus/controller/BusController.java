package com.example.SprintRedbus.controller;

import com.example.SprintRedbus.entity.Bus;
import com.example.SprintRedbus.repository.BusRepository;
import com.example.SprintRedbus.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/buses")
public class BusController {

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private BusService busService;

    @GetMapping("/search")
    public List<Bus> search(@RequestParam String source, @RequestParam String destination){
        return busService.findBuses(source, destination);
    }

    @PostMapping("/add")
    public Bus addBus(@RequestBody Bus bus) {
        return busRepository.save(bus);
    }
}
