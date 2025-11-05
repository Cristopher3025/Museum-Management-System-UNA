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
import java.math.BigInteger;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "ROOMENTRYPRICES")
@NamedQueries({
    @NamedQuery(name = "Roomentryprices.findAll", query = "SELECT r FROM Roomentryprices r"),
    @NamedQuery(name = "Roomentryprices.findByRoomentrypriceid", query = "SELECT r FROM Roomentryprices r WHERE r.roomentrypriceid = :roomentrypriceid"),
    @NamedQuery(name = "Roomentryprices.findByDayofweek", query = "SELECT r FROM Roomentryprices r WHERE r.dayofweek = :dayofweek"),
    @NamedQuery(name = "Roomentryprices.findByPriceroom", query = "SELECT r FROM Roomentryprices r WHERE r.priceroom = :priceroom")})
public class Roomentryprices implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ROOMENTRYPRICEID")
    private Long roomentrypriceid;
    @Column(name = "DAYOFWEEK")
    private String dayofweek;
    @Column(name = "PRICEROOM")
    private Long priceroom;
    @JoinColumn(name = "FK_ROOM_ID", referencedColumnName = "ROOMID")
    @ManyToOne
    private Room fkRoomId;

    public Roomentryprices() {
    }

    public Roomentryprices(String dayofweek, Long priceroom, Room fkRoomId) {
        this.dayofweek = dayofweek;
        this.priceroom = priceroom;
        this.fkRoomId = fkRoomId;
    }

    public Roomentryprices(Long roomentrypriceid) {
        this.roomentrypriceid = roomentrypriceid;
    }

    public Long getRoomentrypriceid() {
        return roomentrypriceid;
    }

    public void setRoomentrypriceid(Long roomentrypriceid) {
        this.roomentrypriceid = roomentrypriceid;
    }

    public String getDayofweek() {
        return dayofweek;
    }

    public void setDayofweek(String dayofweek) {
        this.dayofweek = dayofweek;
    }

    public Long getPriceroom() {
        return priceroom;
    }

    public void setPriceroom(Long priceroom) {
        this.priceroom = priceroom;
    }

    public Room getFkRoomId() {
        return fkRoomId;
    }

    public void setFkRoomId(Room fkRoomId) {
        this.fkRoomId = fkRoomId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (roomentrypriceid != null ? roomentrypriceid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Roomentryprices)) {
            return false;
        }
        Roomentryprices other = (Roomentryprices) object;
        if ((this.roomentrypriceid == null && other.roomentrypriceid != null) || (this.roomentrypriceid != null && !this.roomentrypriceid.equals(other.roomentrypriceid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Roomentryprices[ roomentrypriceid=" + roomentrypriceid + " ]";
    }
    
}
