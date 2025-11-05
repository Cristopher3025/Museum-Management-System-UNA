package appmuseum.client;

import java.util.Date;

public class Ticket {

    private Long ticketid;
    private String datevisit;
    private Long pricetotalticket;
    private String codeqr;
    private Long comisioncalculatecard;
    private String customername;
    private Date datetovisit;
    private Cards cardid;
    private Museum museumid;
    private Room roomid;

    public Ticket(String datevisit, Long pricetotalticket, String codeqr, Long comisioncalculatecard, String customername, Date datetovisit, Cards cardid, Museum museumid, Room roomid) {
        this.datevisit = datevisit;
        this.pricetotalticket = pricetotalticket;
        this.codeqr = codeqr;
        this.comisioncalculatecard = comisioncalculatecard;
        this.customername = customername;
        this.datetovisit = datetovisit;
        this.cardid = cardid;
        this.museumid = museumid;
        this.roomid = roomid;
    }

    public Long getTicketid() {
        return ticketid;
    }

    public void setTicketid(Long ticketid) {
        this.ticketid = ticketid;
    }

    public String getDatevisit() {
        return datevisit;
    }

    public void setDatevisit(String datevisit) {
        this.datevisit = datevisit;
    }

    public Long getPricetotalticket() {
        return pricetotalticket;
    }

    public void setPricetotalticket(Long pricetotalticket) {
        this.pricetotalticket = pricetotalticket;
    }

    public String getCodeqr() {
        return codeqr;
    }

    public void setCodeqr(String codeqr) {
        this.codeqr = codeqr;
    }

    public Long getComisioncalculatecard() {
        return comisioncalculatecard;
    }

    public void setComisioncalculatecard(Long comisioncalculatecard) {
        this.comisioncalculatecard = comisioncalculatecard;
    }

    public String getCustomername() {
        return customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public Date getDatetovisit() {
        return datetovisit;
    }

    public void setDatetovisit(Date datetovisit) {
        this.datetovisit = datetovisit;
    }

    public Cards getCardid() {
        return cardid;
    }

    public void setCardid(Cards cardid) {
        this.cardid = cardid;
    }

    public Museum getMuseumid() {
        return museumid;
    }

    public void setMuseumid(Museum museumid) {
        this.museumid = museumid;
    }

    public Room getRoomid() {
        return roomid;
    }

    public void setRoomid(Room roomid) {
        this.roomid = roomid;
    }

}
