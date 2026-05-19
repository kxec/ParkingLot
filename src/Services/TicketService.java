package Services;

import Models.*;
import Models.Enums.VehicleType;

public class TicketService {

    private GateService gateService;
    private VehicleService vehicleService;


    public TicketService( GateService gs , VehicleService vs)
    {
        this.gateService = gs;
        this.vehicleService = vs;
    }

    public Ticket generateTicket(String vehicleNumber , Long gateId , VehicleType vehicleType)
    {
        Gate gate = gateService.getGatebyId(gateId);
        Operator currOperator = gate.getCurrentOperator();
        Vehicle currvehicle = vehicleService.registerVehicle(vehicleNumber , vehicleType);



    }


}
