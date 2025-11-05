/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "ROOM")
@NamedQueries({
    @NamedQuery(name = "Room.findAll", query = "SELECT r FROM Room r"),
    @NamedQuery(name = "Room.findByRoomid", query = "SELECT r FROM Room r WHERE r.roomid = :roomid"),
    @NamedQuery(name = "Room.findByRoomname", query = "SELECT r FROM Room r WHERE r.roomname = :roomname"),
    @NamedQuery(name = "Room.findByRoomdescription", query = "SELECT r FROM Room r WHERE r.roomdescription = :roomdescription")})
public class Room implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ROOMID")
    private Long roomid;
    @Column(name = "ROOMNAME")
    private String roomname;
    @Column(name = "ROOMDESCRIPTION")
    private String roomdescription;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomid")
    private Collection<Validationticket> validationticketCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomid")
    private Collection<Themes> themesCollection;
    @OneToMany(mappedBy = "fkRoomId")
    private Collection<Roomentryprices> roomentrypricesCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomid")
    private Collection<CollectionM> collectionsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomid")
    private Collection<Ticketrooms> ticketroomsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomid")
    private Collection<Reviewsrooms> reviewsroomsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "roomid")
    private Collection<Averagereview> averagereviewCollection;
    @OneToMany(mappedBy = "roomid")
    private Collection<Ticket> ticketCollection;
    @JoinColumn(name = "MUSEUMID", referencedColumnName = "MUSEUMID")
    @ManyToOne
    private Museum museumid;

    public Room() {
    }

    public Room(String roomname, String roomdescription, Museum museumid) {
        this.roomname = roomname;
        this.roomdescription = roomdescription;
        this.museumid = museumid;
    }

    public Room(Long roomid) {
        this.roomid = roomid;
    }

    public Long getRoomid() {
        return roomid;
    }

    public void setRoomid(Long roomid) {
        this.roomid = roomid;
    }

    public String getRoomname() {
        return roomname;
    }

    public void setRoomname(String roomname) {
        this.roomname = roomname;
    }

    public String getRoomdescription() {
        return roomdescription;
    }

    public void setRoomdescription(String roomdescription) {
        this.roomdescription = roomdescription;
    }

   

    public void setValidationticketCollection(Collection<Validationticket> validationticketCollection) {
        this.validationticketCollection = validationticketCollection;
    }

    

    public void setThemesCollection(Collection<Themes> themesCollection) {
        this.themesCollection = themesCollection;
    }

    

    public void setRoomentrypricesCollection(Collection<Roomentryprices> roomentrypricesCollection) {
        this.roomentrypricesCollection = roomentrypricesCollection;
    }

    

    public void setCollectionsCollection(Collection<CollectionM> collectionsCollection) {
        this.collectionsCollection = collectionsCollection;
    }

    

    public void setAveragereviewCollection(Collection<Averagereview> averagereviewCollection) {
        this.averagereviewCollection = averagereviewCollection;
    }

    

    public void setTicketCollection(Collection<Ticket> ticketCollection) {
        this.ticketCollection = ticketCollection;
    }

    public Museum getMuseumid() {
        return museumid;
    }

    public void setMuseumid(Museum museumid) {
        this.museumid = museumid;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (roomid != null ? roomid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Room)) {
            return false;
        }
        Room other = (Room) object;
        if ((this.roomid == null && other.roomid != null) || (this.roomid != null && !this.roomid.equals(other.roomid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return roomname;
    }



    
}
