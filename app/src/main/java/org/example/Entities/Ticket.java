package org.example.Entities;
import java.util.Date;

public class Ticket {
    private String ticketId;

    private String userId;

    private String source;

    private String destination;

    private Date dateOftravel;

    private Train train;

    public Ticket(String ticketId,String userId,String source,String destination,Date dateOftravel,Train train){
        this.ticketId=ticketId;

        this. userId=userId;

        this.source=source;

        this.destination=destination;

        this.dateOftravel=dateOftravel;

        this.train=train;
    }

    public String getTicketId(){
        return ticketId;
    }

    public String getUserId(){
        return userId;
    }

    public String getSource(){
        return source;
    }

    public String getDestination(){
        return destination;
    }

    public Date getDateOftravel(){
        return dateOftravel;
    }

    public Train train(){
        return train;
    }

    public String getTicketInfo(){
        return String.format("Ticket Id : %s belong to user %s from %s to %s on %s ",ticketId
        ,userId,source,destination,dateOftravel);
    }

}
