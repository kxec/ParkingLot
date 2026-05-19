package Repositories;

import Models.ParkingLot;

import java.util.HashMap;
import java.util.Optional;

public class ParkingLotRepository {

    HashMap<Long , ParkingLot> parkingLotDB;

    public ParkingLotRepository()
    {
        this.parkingLotDB = new HashMap<>();
    }

    public Optional<ParkingLot> getParkingLotById(Long parkingLotId)
    {
        if(parkingLotDB.containsKey(parkingLotId)) return Optional.of(parkingLotDB.get(parkingLotId));
        return Optional.empty();

    }

}
