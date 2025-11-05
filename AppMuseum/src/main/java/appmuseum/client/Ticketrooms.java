package appmuseum.client;

public class Ticketrooms {

    private Long ticketroomid;
    private Room roomid;
    private Ticket ticketid;

    public Ticketrooms(Long ticketroomid) {
        this.ticketroomid = ticketroomid;
    }

    public Long getTicketroomid() {
        return ticketroomid;
    }

    public void setTicketroomid(Long ticketroomid) {
        this.ticketroomid = ticketroomid;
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
