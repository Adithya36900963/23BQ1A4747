package com.example.vehicle_scheduling.services;

import java.util.List;

import com.example.vehicle_scheduling.models.Vehicle;


public interface SchedularService {
     List<Vehicle> solveKnapsack(
            List<Vehicle> vehicles,
            int hours);
}
