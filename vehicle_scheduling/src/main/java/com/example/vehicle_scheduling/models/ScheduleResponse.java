package com.example.vehicle_scheduling.models;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleResponse {

    private int depotId;

    private int mechanicHours;

    private int totalDuration;

    private int totalImpact;

    private List<Vehicle> selectedTasks;
}
