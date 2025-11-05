/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package museum.webservice.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "TICKETROOMS")
@NamedQueries({
    @NamedQuery(name = "Ticketrooms.findAll", query = "SELECT t FROM Ticketrooms t"),
    @NamedQuery(name = "Ticketrooms.findByTicketroomid", query = "SELECT t FROM Ticketrooms t WHERE t.ticketroomid = :ticketroomid")})
public class Ticketrooms implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "TICKETROOMID")
    private Long ticketroomid;
    @JoinColumn(name = "ROOMID", referencedColumnName = "ROOMID")
    @ManyToOne(optional = false)
    private Room roomid;
    @JoinColumn(name = "TICKETID", referencedColumnName = "TICKETID")
    @ManyToOne(optional = false)
    private Ticket ticketid;

    public Ticketrooms() {
    }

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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (ticketroomid != null ? ticketroomid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Ticketrooms)) {
            return false;
        }
        Ticketrooms other = (Ticketrooms) object;
        if ((this.ticketroomid == null && other.ticketroomid != null) || (this.ticketroomid != null && !this.ticketroomid.equals(other.ticketroomid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Ticketrooms[ ticketroomid=" + ticketroomid + " ]";
    }
    
}
