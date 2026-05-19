package Exceptions;

public class ParkingLotNotFoundException extends RuntimeException {
    public ParkingLotNotFoundException() {
        super("ParkingLot Not Found , Please check the GateId ");
    }
}
