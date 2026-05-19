import Controllers.TicketController;
import DTOs.GenerateTicketRequestDTO;
import DTOs.GenerateTicketResponseDTO;
import Exceptions.TicketGenerationException;
import Models.Enums.VehicleType;
import Services.TicketService;

public class Client {


    public static void main(String[] args) throws TicketGenerationException
    {
        TicketService ts = new TicketService();
        TicketController tc = new TicketController(ts);
        GenerateTicketRequestDTO gtReq = new GenerateTicketRequestDTO("UP8312" , 14L , VehicleType.MEDIUM);

        GenerateTicketResponseDTO gtRes = tc.generateTicket(gtReq);



    }


}
