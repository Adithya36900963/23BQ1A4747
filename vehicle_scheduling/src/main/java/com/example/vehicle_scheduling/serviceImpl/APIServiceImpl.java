package com.example.vehicle_scheduling.serviceImpl;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.vehicle_scheduling.models.DepotResponse;
import com.example.vehicle_scheduling.models.Depots;
import com.example.vehicle_scheduling.models.Vehicle;
import com.example.vehicle_scheduling.models.VehicleResponse;
import com.example.vehicle_scheduling.services.APIService;
import com.example.vehicle_scheduling.services.LogService;

import org.springframework.beans.factory.annotation.Value;

@Service
public class APIServiceImpl  implements APIService{
     @Value("${api.token}")
    private String token;

    @Value("${api.base-url}")
    private String baseUrl;
    private LogService logService;

    private final RestTemplate restTemplate = new RestTemplate();
    public APIServiceImpl(LogService logService)
    {
        this.logService=logService;
    }
    @Override
    public List<Depots> getDepots() {

        HttpHeaders headers = authorizedHeaders();
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        logService.log("INFO", "Fetching depots");
        ResponseEntity<DepotResponse> response =
        restTemplate.exchange(
                baseUrl + "/depots",
                HttpMethod.GET,
                entity,
                DepotResponse.class
        );
         logService.log(
                "INFO",
                "Depots fetched successfully"
        );
        
        
        return  response.getBody().getDepots(); 
    }

    @Override
    public List<Vehicle> getVehicles() {
        HttpHeaders headers = authorizedHeaders();

        HttpEntity<Void> entity = new HttpEntity<>(headers);
        logService.log("INFO", "Fetching vehicles");
       ResponseEntity<VehicleResponse> response =
        restTemplate.exchange(
                baseUrl + "/vehicles",
                HttpMethod.GET,
                entity,
                VehicleResponse.class
        );
        logService.log("INFO", "Vehicles fetched sucessfully");

        
        
        return  response.getBody().getVehicles();  
    }

    private HttpHeaders authorizedHeaders() {
        HttpHeaders headers = new HttpHeaders();
        if (token != null && !token.isBlank()) {
            headers.setBearerAuth(token);
        }
        return headers;
    }
}
