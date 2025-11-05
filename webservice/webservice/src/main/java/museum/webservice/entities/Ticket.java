package museum.webservice.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "TICKET")
@NamedQueries({
    @NamedQuery(name = "Ticket.findAll", query = "SELECT t FROM Ticket t"),
    @NamedQuery(name = "Ticket.findByTicketid", query = "SELECT t FROM Ticket t WHERE t.ticketid = :ticketid"),
    @NamedQuery(name = "Ticket.findByDatevisit", query = "SELECT t FROM Ticket t WHERE t.datevisit = :datevisit"),
    @NamedQuery(name = "Ticket.findByPricetotalticket", query = "SELECT t FROM Ticket t WHERE t.pricetotalticket = :pricetotalticket"),
    @NamedQuery(name = "Ticket.findByCodeqr", query = "SELECT t FROM Ticket t WHERE t.codeqr = :codeqr"),
    @NamedQuery(name = "Ticket.findByComisioncalculatecard", query = "SELECT t FROM Ticket t WHERE t.comisioncalculatecard = :comisioncalculatecard"),
    @NamedQuery(name = "Ticket.findByCustomername", query = "SELECT t FROM Ticket t WHERE t.customername = :customername"),
    @NamedQuery(name = "Ticket.findByDatetovisit", query = "SELECT t FROM Ticket t WHERE t.datetovisit = :datetovisit")})
public class Ticket implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ticket_seq_gen")
    @SequenceGenerator(name = "ticket_seq_gen", sequenceName = "TICKET_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "TICKETID")
    private Long ticketid;
    @Column(name = "DATEVISIT")
    private String datevisit;
    @Column(name = "PRICETOTALTICKET")
    private Long pricetotalticket;
    @Column(name = "CODEQR")
    private String codeqr;
    @Column(name = "COMISIONCALCULATECARD")
    private Long comisioncalculatecard;
    @Column(name = "CUSTOMERNAME")
    private String customername;
    @Column(name = "DATETOVISIT")
    @Temporal(TemporalType.DATE)
    private Date datetovisit;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ticketid")
    private Collection<Validationticket> validationticketCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ticketid")
    private Collection<Ticketrooms> ticketroomsCollection;
    @JoinColumn(name = "CARDID", referencedColumnName = "CARDID")
    @ManyToOne(optional = false)
    private Cards cardid;
    @JoinColumn(name = "MUSEUMID", referencedColumnName = "MUSEUMID")
    @ManyToOne
    private Museum museumid;
    @JoinColumn(name = "ROOMID", referencedColumnName = "ROOMID")
    @ManyToOne
    private Room roomid;

    public Ticket() {
    }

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

    public Ticket(Long ticketid) {
        this.ticketid = ticketid;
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

    public void setTicketroomsCollection(Collection<Ticketrooms> ticketroomsCollection) {
        this.ticketroomsCollection = ticketroomsCollection;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (ticketid != null ? ticketid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Ticket)) {
            return false;
        }
        Ticket other = (Ticket) object;
        if ((this.ticketid == null && other.ticketid != null) || (this.ticketid != null && !this.ticketid.equals(other.ticketid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Ticket[ ticketid=" + ticketid + " ]";
    }
    
}
