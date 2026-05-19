package Services.Strategies;

import Models.Booth;
import Models.Enums.BoothStatus;
import Models.Enums.VehicleType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FarthestBoothAllocationStrategy implements BoothAllocationStrategy{

    public Booth assignBooth(List<Booth> booths , VehicleType vehicleType) {

        List<Booth> reversed = new ArrayList<>(booths);
        Collections.reverse(reversed);

        for(Booth booth : reversed)
        {
            if(booth.getBoothStatus().equals(BoothStatus.AVAILABLE) && booth.getSupportedVehicleType().equals(vehicleType))
            {
                return booth;
            }

        }

        return null;
    }
}
