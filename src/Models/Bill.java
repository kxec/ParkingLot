package Models;

import java.util.Date;
import java.util.List;

public class Bill extends BaseModel{

    private Date exitTime;
    private  Gate exitGate;
    private Operator operator;
    private int amount;
    private Ticket ticket;
    private List<Payment> payments;

    public void setExitTime(Date exitTime) {
        this.exitTime = exitTime;
    }

    public void setExitGate(Gate exitGate) {
        this.exitGate = exitGate;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public Date getExitTime() {
        return exitTime;
    }

    public Gate getExitGate() {
        return exitGate;
    }

    public Operator getOperator() {
        return operator;
    }

    public int getAmount() {
        return amount;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public List<Payment> getPayments() {
        return payments;
    }
}
