package com.example.vehicle_scheduling.serviceImpl;

import org.springframework.stereotype.Service;

import com.example.vehicle_scheduling.services.LogService;

@Service
public class LogServiceImpl implements LogService{

    @Override
    public void log(String level, String message) {
         System.out.println(
                "[" + level + "] " + message
        );
    }
    
}
