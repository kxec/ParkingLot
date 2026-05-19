package Exceptions;

public class GateNotFoundException extends Exception{

    public GateNotFoundException()
    {
        super("Gate Id entered is invalid");
    }
}
