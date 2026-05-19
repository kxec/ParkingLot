import Controllers.TicketController;
import DTOs.GenerateTicketRequestDTO;
import DTOs.GenerateTicketResponseDTO;
import Exceptions.TicketGenerationException;
import Models.Enums.VehicleType;
import Repositories.GateRepository;
import Repositories.ParkingLotRepository;
import Repositories.TicketRepository;
import Repositories.VehicleRepository;
import Services.BoothService;
import Services.GateService;
import Services.Strategies.BoothAllocationStrategy;
import Services.Strategies.NearestBoothAllocationStrategy;
import Services.TicketService;
import Services.VehicleService;

public class Client {


    public static void main(String[] args) throws TicketGenerationException
    {
        BoothAllocationStrategy boothAllocationStrategy = new NearestBoothAllocationStrategy();
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        BoothService boothService = new BoothService(parkingLotRepository , boothAllocationStrategy);

        VehicleRepository vehicleRepository = new VehicleRepository();
        VehicleService vehicleService = new VehicleService(vehicleRepository);

        GateRepository gateRepository = new GateRepository();
        GateService gateService = new GateService(gateRepository);


        TicketRepository ticketRepository = new TicketRepository();
        TicketService ticketService = new TicketService(gateService , vehicleService , boothService , ticketRepository);
        TicketController ticketController = new TicketController(ticketService);


        GenerateTicketRequestDTO gtReq = new GenerateTicketRequestDTO("UP8312" , 14L , VehicleType.MEDIUM);

        GenerateTicketResponseDTO gtRes = ticketController.generateTicket(gtReq);

    }


}
