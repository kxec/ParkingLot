package Repositories;

import Models.Vehicle;

import java.util.HashMap;
import java.util.Optional;

public class VehicleRepository {

    private HashMap<Long , Vehicle> vehicleDB;

    public VehicleRepository()
    {
        this.vehicleDB = new HashMap<>();
    }

    public Optional<Vehicle> fetchVehicleByNumber(String vehicleNumber)
    {
        for(Vehicle vehicle : vehicleDB.values())
        {
            if(vehicle.getVehicleNumber().equals(vehicleNumber)) return Optional.of(vehicle);
        }

        return Optional.empty();
    }

    public Vehicle save(Vehicle vehicle)
    {
        if(vehicle.getId() == null)
        {
            Long id = vehicleDB.size() + 1L;
            vehicle.setId(id);
        }
        vehicleDB.put(vehicle.getId() , vehicle);
        return vehicle;
    }

}
