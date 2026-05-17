package Models;

import Models.Enums.BoothStatus;
import Models.Enums.VehicleType;

public class Booth extends BaseModel{

    private String number;
    private ParkingLot parkingLot;
    private VehicleType supportedVehicleType;
    private BoothStatus boothStatus;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public ParkingLot getParkingLot() {
        return parkingLot;
    }

    public void setParkingLot(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public VehicleType getSupportedVehicleType() {
        return supportedVehicleType;
    }

    public void setSupportedVehicleType(VehicleType supportedVehicleType) {
        this.supportedVehicleType = supportedVehicleType;
    }

    public BoothStatus getBoothStatus() {
        return boothStatus;
    }

    public void setBoothStatus(BoothStatus boothStatus) {
        this.boothStatus = boothStatus;
    }
}
