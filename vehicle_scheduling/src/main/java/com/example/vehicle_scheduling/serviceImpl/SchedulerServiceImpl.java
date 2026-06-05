package com.example.vehicle_scheduling.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.vehicle_scheduling.models.Vehicle;
import com.example.vehicle_scheduling.services.SchedularService;

@Service
public class SchedulerServiceImpl implements SchedularService {

    public List<Vehicle> solveKnapsack(
            List<Vehicle> vehicles,
            int hours)
    {

        int n = vehicles.size();

        int[][] dp = new int[n + 1][hours + 1];

        for (int i = 1; i <= n; i++) {

            Vehicle v = vehicles.get(i - 1);

            for (int h = 0; h <= hours; h++) {

                if (v.getDuration() <= h) {

                    dp[i][h] = Math.max(
                            dp[i - 1][h],
                            v.getImpact()
                                    + dp[i - 1][h - v.getDuration()]
                    );

                } else {

                    dp[i][h] = dp[i - 1][h];
                }
            }
        }

        List<Vehicle> selected = new ArrayList<>();

        int h = hours;

        for (int i = n; i > 0; i--) {

            if (dp[i][h] != dp[i - 1][h]) {

                Vehicle v = vehicles.get(i - 1);

                selected.add(v);

                h -= v.getDuration();
            }
        }

        return selected;
    }
}

