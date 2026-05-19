package DTOs;

public class GenerateTicketResponseDTO {

    private Long ticketId;
    private ResponseStatus status;
    private String message;

    public void setStatus(ResponseStatus status) {
        this.status = status;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
