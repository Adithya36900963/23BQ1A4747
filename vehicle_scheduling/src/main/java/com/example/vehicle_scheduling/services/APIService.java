package com.example.vehicle_scheduling.services;

import java.util.List;


import com.example.vehicle_scheduling.models.Depots;
import com.example.vehicle_scheduling.models.Vehicle;

public interface APIService {

    public List<Depots> getDepots();
    public List<Vehicle> getVehicles();
}
