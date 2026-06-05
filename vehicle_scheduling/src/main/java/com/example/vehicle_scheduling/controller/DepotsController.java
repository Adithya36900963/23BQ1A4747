package com.example.vehicle_scheduling.controller;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vehicle_scheduling.models.Depots;
import com.example.vehicle_scheduling.models.Vehicle;
import com.example.vehicle_scheduling.services.APIService;

@RestController
@RequestMapping("/api")
public class DepotsController {
    
    private APIService apiService;
    public DepotsController(APIService apiService)
    {
        this.apiService=apiService;
    }
    @GetMapping("/depots")
    public List<Depots> getDepots()
    {
        return apiService.getDepots();
    }  
    @GetMapping("/vehicles")
    public List<Vehicle> getvehicles()
    {
        return apiService.getVehicles();
    }    
}
