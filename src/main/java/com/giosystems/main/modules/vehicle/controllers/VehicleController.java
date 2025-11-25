package com.giosystems.main.modules.vehicle.controllers;

import com.giosystems.main.modules.vehicle.entities.VehicleEntity;
import com.giosystems.main.modules.vehicle.repositories.VehicleRepository;
import com.giosystems.main.modules.vehicle.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleEntity save(@RequestBody VehicleEntity vehicle) {
        try {
            return vehicleService.save(vehicle);
        }  catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<VehicleEntity> findAll() {
        try {
            return vehicleService.findAll();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }

    }
}
