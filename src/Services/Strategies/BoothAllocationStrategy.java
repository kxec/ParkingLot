package Services.Strategies;

import Models.Booth;
import Models.Enums.VehicleType;
import Models.Gate;

public interface BoothAllocationStrategy {
    Booth assignBooth(VehicleType vehicleType, Gate gate);
}
