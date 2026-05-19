package Services.Strategies;

import Models.Booth;
import Models.Enums.VehicleType;
import Models.Gate;

import java.util.List;

public interface BoothAllocationStrategy {
    Booth assignBooth(List<Booth> booths , VehicleType vehicleType);
}
