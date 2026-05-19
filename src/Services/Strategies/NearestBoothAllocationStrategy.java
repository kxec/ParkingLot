package Services.Strategies;

import Models.Booth;
import Models.Enums.BoothStatus;
import Models.Enums.VehicleType;
import Models.Gate;

import java.util.List;

public class NearestBoothAllocationStrategy implements BoothAllocationStrategy{

    public Booth assignBooth(List<Booth> booths , VehicleType vehicleType) {

        for(Booth booth : booths)
        {
            if(booth.getBoothStatus().equals(BoothStatus.AVAILABLE) && booth.getSupportedVehicleType().equals(vehicleType))
            {
                return booth;
            }

        }

        return null;
    }
}
