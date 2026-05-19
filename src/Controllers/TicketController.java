package Controllers;

import DTOs.GenerateTicketRequestDTO;
import DTOs.GenerateTicketResponseDTO;
import DTOs.ResponseStatus;
import Exceptions.TicketGenerationException;
import Models.Ticket;
import Services.TicketService;

public class TicketController {

    private TicketService ticketService;

    public TicketController(TicketService ts)
    {
        this.ticketService = ts;
    }

    public GenerateTicketResponseDTO generateTicket(GenerateTicketRequestDTO gtReq) {

        GenerateTicketResponseDTO gtRes = new GenerateTicketResponseDTO();
        try{

            Ticket ticket = ticketService.generateTicket(gtReq.getVehicleNumber(), gtReq.getGateId() , gtReq.getVehicleType());
            gtRes.setTicketId(ticket.getId());
            gtRes.setMessage("Ticket Id " + ticket.getId() + " generated successfully");
            gtRes.setStatus(ResponseStatus.SUCCESS);

            return gtRes;

        } catch (Exception e){

//                throw new TicketGenerationException();
                gtRes.setStatus(ResponseStatus.FAILURE);
                gtRes.setMessage("Ticket id Generation Failed");

        }

        return gtRes;

    }

}
