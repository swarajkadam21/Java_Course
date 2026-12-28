
package com.techforge.vehiclemanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.techforge.vehiclemanagement.entity.Vehicle;
import com.techforge.vehiclemanagement.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // POST - Add vehicle
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }

    // GET - Display all vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    // GET - Search vehicle by ID
    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable Integer id) {
        return vehicleService.getVehicleById(id);
    }

    // PUT - Update vehicle
    @PutMapping("/{id}")
    public Vehicle updateVehicle(
            @PathVariable Integer id,
            @RequestBody Vehicle vehicle) {

        return vehicleService.updateVehicle(id, vehicle);
    }

    // DELETE - Delete vehicle
    @DeleteMapping("/{id}")
    public String deleteVehicle(@PathVariable Integer id) {

        vehicleService.deleteVehicle(id);

        return "Vehicle deleted successfully!";
    }
}
