
package com.techforge.vehiclemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.techforge.vehiclemanagement.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

}
