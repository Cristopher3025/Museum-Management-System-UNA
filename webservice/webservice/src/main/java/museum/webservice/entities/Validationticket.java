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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "VALIDATIONTICKET")
@NamedQueries({
    @NamedQuery(name = "Validationticket.findAll", query = "SELECT v FROM Validationticket v"),
    @NamedQuery(name = "Validationticket.findByValidationticketid", query = "SELECT v FROM Validationticket v WHERE v.validationticketid = :validationticketid"),
    @NamedQuery(name = "Validationticket.findByDatevalidationticket", query = "SELECT v FROM Validationticket v WHERE v.datevalidationticket = :datevalidationticket"),
    @NamedQuery(name = "Validationticket.findByValidation", query = "SELECT v FROM Validationticket v WHERE v.validation = :validation")})
public class Validationticket implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "VALIDATIONTICKETID")
    private Long validationticketid;
    @Column(name = "DATEVALIDATIONTICKET")
    @Temporal(TemporalType.TIMESTAMP)
    private Date datevalidationticket;
    @Column(name = "VALIDATION")
    private String validation;
    @JoinColumn(name = "ROOMID", referencedColumnName = "ROOMID")
    @ManyToOne(optional = false)
    private Room roomid;
    @JoinColumn(name = "TICKETID", referencedColumnName = "TICKETID")
    @ManyToOne(optional = false)
    private Ticket ticketid;

    public Validationticket() {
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (validationticketid != null ? validationticketid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Validationticket)) {
            return false;
        }
        Validationticket other = (Validationticket) object;
        if ((this.validationticketid == null && other.validationticketid != null) || (this.validationticketid != null && !this.validationticketid.equals(other.validationticketid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Validationticket[ validationticketid=" + validationticketid + " ]";
    }
    
}
