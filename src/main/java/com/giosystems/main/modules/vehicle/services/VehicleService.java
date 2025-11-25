package com.giosystems.main.modules.vehicle.services;

import com.giosystems.main.modules.vehicle.entities.VehicleEntity;
import com.giosystems.main.modules.vehicle.repositories.VehicleRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;

    public VehicleEntity save(VehicleEntity vehicle) throws BadRequestException {
        if ( vehicle.getName() == null ) {
            throw new BadRequestException("Name is required");
        }
        return vehicleRepository.save(vehicle);
    }

    public List<VehicleEntity> findAll() {
        return vehicleRepository.findAll();
    }

}
