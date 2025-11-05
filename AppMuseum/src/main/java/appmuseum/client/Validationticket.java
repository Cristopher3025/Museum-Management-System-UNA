package appmuseum.client;

import java.util.Date;

public class Validationticket {

    private Long validationticketid;
    private Date datevalidationticket;
    private String validation;
    private Room roomid;
    private Ticket ticketid;
    public Validationticket(){
        
    }
    public Validationticket(Long validationticketid) {
        this.validationticketid = validationticketid;
    }


    public Long getValidationticketid() {
        return validationticketid;
    }

    public void setValidationticketid(Long validationticketid) {
        this.validationticketid = validationticketid;
    }

    public Date getDatevalidationticket() {
        return datevalidationticket;
    }

    public void setDatevalidationticket(Date datevalidationticket) {
        this.datevalidationticket = datevalidationticket;
    }

    public String getValidation() {
        return validation;
    }

    public void setValidation(String validation) {
        this.validation = validation;
    }

    public Room getRoomid() {
        return roomid;
    }

    public void setRoomid(Room roomid) {
        this.roomid = roomid;
    }

    public Ticket getTicketid() {
        return ticketid;
    }

    public void setTicketid(Ticket ticketid) {
        this.ticketid = ticketid;
    }
    

}
