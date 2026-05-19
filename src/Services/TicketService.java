package Services;
import Exceptions.GateNotFoundException;
import Models.*;
import Models.Enums.VehicleType;
import Repositories.TicketRepository;

import java.util.Date;

public class TicketService {

    private GateService gateService;
    private VehicleService vehicleService;
    private BoothService boothService;
    private TicketRepository ticketRepository;


    public TicketService( GateService gs , VehicleService vs , BoothService bs , TicketRepository tp)
    {
        this.gateService = gs;
        this.vehicleService = vs;
        this.boothService = bs;
        this.ticketRepository = tp;
    }

    public Ticket generateTicket(String vehicleNumber , Long gateId , VehicleType vehicleType) throws GateNotFoundException
    {
        Gate gate = gateService.getGateById(gateId);
        Operator currOperator = gate.getCurrentOperator();
        Vehicle currVehicle = vehicleService.registerVehicle(vehicleNumber , vehicleType);
        Booth assignedBooth = boothService.allocateBooth(vehicleType , gateId);

        Ticket ticket = new Ticket();
        ticket.setGate(gate);
        ticket.setOperator(currOperator);
        ticket.setVehicle(currVehicle);
        ticket.setAssignedBooth(assignedBooth);
        ticket.setEntryTime(new Date());

        Ticket savedTicket = ticketRepository.save(ticket);

        return savedTicket;

    }


}
