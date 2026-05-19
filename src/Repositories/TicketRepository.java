package Repositories;

import Models.Ticket;

import java.util.HashMap;

public class TicketRepository {

    private HashMap<Long , Ticket> ticketDB;

    public TicketRepository()
    {
        ticketDB = new HashMap<>();
    }

    public Ticket save(Ticket ticket)
    {
        if(ticket.getId() == null)
        {
            Long id = ticketDB.size() + 1L;
            ticket.setId(id);
        }

        ticketDB.put(ticket.getId() , ticket);
        return ticket;
    }

}
