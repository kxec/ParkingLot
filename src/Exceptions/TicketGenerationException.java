package Exceptions;

public class TicketGenerationException extends Exception{

    public TicketGenerationException()
    {
        super("Error while generating Ticket id");
    }
}
