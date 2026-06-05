package com.example.vehicle_scheduling.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vehicle_scheduling.models.Depots;
import com.example.vehicle_scheduling.models.ScheduleResponse;
import com.example.vehicle_scheduling.models.Vehicle;
import com.example.vehicle_scheduling.services.APIService;
import com.example.vehicle_scheduling.services.SchedularService;


@RestController
@RequestMapping("/scheduler")
public class ScheduleController {
    private final APIService apiService;
    private final SchedularService schedularService;

    public ScheduleController(APIService apiService, SchedularService schedularService) {
        this.apiService = apiService;
        this.schedularService = schedularService;
    }

    @GetMapping
    public List<ScheduleResponse> schedule() {
        List<Depots> depots = apiService.getDepots();
        List<Vehicle> vehicles = apiService.getVehicles();
        List<ScheduleResponse> result = new ArrayList<>();

        for (Depots depot : depots) {
            List<Vehicle> selected = schedularService.solveKnapsack(
                    vehicles,
                    depot.getMechanicHours()
            );

            int totalDuration = selected.stream()
                    .mapToInt(Vehicle::getDuration)
                    .sum();

            int totalImpact = selected.stream()
                    .mapToInt(Vehicle::getImpact)
                    .sum();

            result.add(new ScheduleResponse(
                    depot.getID(),
                    depot.getMechanicHours(),
                    totalDuration,
                    totalImpact,
                    selected
            ));
        }

        return result;
    }
}
