package com.example.vehicle_scheduling.models;

import java.util.List;

import lombok.Data;

@Data
public class VehicleResponse {
    private List<Vehicle> vehicles;
}
