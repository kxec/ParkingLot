package DTOs;

import Models.Enums.VehicleType;

public class GenerateTicketRequestDTO {

    private String vehicleNumber;
    private VehicleType vehicleType;
    private Long gateId;

    public GenerateTicketRequestDTO(String vehicleNumber, Long gateId, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.gateId = gateId;
        this.vehicleType = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public Long getGateId() {
        return gateId;
    }
}
