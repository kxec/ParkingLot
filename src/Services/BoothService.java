package Services;

import Exceptions.BoothNotAvailableException;
import Exceptions.ParkingLotNotFoundException;
import Models.Booth;
import Models.Enums.VehicleType;
import Models.Gate;
import Models.ParkingLot;
import Repositories.ParkingLotRepository;
import Services.Strategies.BoothAllocationStrategy;

import java.util.List;
import java.util.Optional;

public class BoothService {

    private ParkingLotRepository parkingLotRepository;
    private BoothAllocationStrategy boothAllocationStrategy;

    public BoothService(ParkingLotRepository parkingLotRepository , BoothAllocationStrategy boothAllocationStrategy)
    {
        this.parkingLotRepository = parkingLotRepository;
        this.boothAllocationStrategy = boothAllocationStrategy;
    }

    public Booth allocateBooth(VehicleType vehicleType , Gate gate)
    {

        Optional<ParkingLot> parkingLotWrapper = parkingLotRepository.getParkingLotById(gate.getParkingLot().getId());

        if(parkingLotWrapper.isPresent()) {

            List<Booth> booths = parkingLotWrapper.get().getBooths();

            Booth booth = boothAllocationStrategy.assignBooth(booths , vehicleType);

            if(booth == null) throw new BoothNotAvailableException();

            return booth;

        }

        throw new ParkingLotNotFoundException();

    }

}
