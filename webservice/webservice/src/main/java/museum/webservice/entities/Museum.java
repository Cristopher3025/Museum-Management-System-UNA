package museum.webservice.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "MUSEUM")
@NamedQueries({
    @NamedQuery(name = "Museum.findAll", query = "SELECT m FROM Museum m"),
    @NamedQuery(name = "Museum.findByMuseumid", query = "SELECT m FROM Museum m WHERE m.museumid = :museumid"),
    @NamedQuery(name = "Museum.findByMuseumname", query = "SELECT m FROM Museum m WHERE m.museumname = :museumname"),
    @NamedQuery(name = "Museum.findByMuseumtype", query = "SELECT m FROM Museum m WHERE m.museumtype = :museumtype"),
    @NamedQuery(name = "Museum.findByMuseumubication", query = "SELECT m FROM Museum m WHERE m.museumubication = :museumubication"),
    @NamedQuery(name = "Museum.findByMuseumfoundingdate", query = "SELECT m FROM Museum m WHERE m.museumfoundingdate = :museumfoundingdate"),
    @NamedQuery(name = "Museum.findByMuseumdirectorname", query = "SELECT m FROM Museum m WHERE m.museumdirectorname = :museumdirectorname"),
    @NamedQuery(name = "Museum.findByMuseumwebsite", query = "SELECT m FROM Museum m WHERE m.museumwebsite = :museumwebsite")})
public class Museum implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "MUSEUMID")
    private Long museumid;
    @Basic(optional = false)
    @Column(name = "MUSEUMNAME")
    private String museumname;
    @Column(name = "MUSEUMTYPE")
    private String museumtype;
    @Column(name = "MUSEUMUBICATION")
    private String museumubication;
    @Column(name = "MUSEUMFOUNDINGDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date museumfoundingdate;
    @Column(name = "MUSEUMDIRECTORNAME")
    private String museumdirectorname;
    @Column(name = "MUSEUMWEBSITE")
    private String museumwebsite;
    @OneToMany(mappedBy = "museumid")
    private Collection<Ticket> ticketCollection;
    @OneToMany(mappedBy = "museumid")
    private Collection<Room> roomCollection;

    public Museum() {
    }
     public Museum(String prm_museumName, String prm_museumType, String prm_museumUbication, String prm_directorNameMuseum, String prm_museumWebSite) {
        this.museumname = prm_museumName;
        this.museumtype = prm_museumType;
        this.museumubication = prm_museumUbication;
        this.museumdirectorname = prm_directorNameMuseum;
        this.museumwebsite = prm_museumWebSite;

    }

    public Museum(Long museumid) {
        this.museumid = museumid;
    }

    public Museum(Long museumid, String museumname) {
        this.museumid = museumid;
        this.museumname = museumname;
    }

    public Long getMuseumid() {
        return museumid;
    }

    public void setMuseumid(Long museumid) {
        this.museumid = museumid;
    }

    public String getMuseumname() {
        return museumname;
    }

    public void setMuseumname(String museumname) {
        this.museumname = museumname;
    }

    public String getMuseumtype() {
        return museumtype;
    }

    public void setMuseumtype(String museumtype) {
        this.museumtype = museumtype;
    }

    public String getMuseumubication() {
        return museumubication;
    }

    public void setMuseumubication(String museumubication) {
        this.museumubication = museumubication;
    }

    public Date getMuseumfoundingdate() {
        return museumfoundingdate;
    }

    public void setMuseumfoundingdate(Date museumfoundingdate) {
        this.museumfoundingdate = museumfoundingdate;
    }

    public String getMuseumdirectorname() {
        return museumdirectorname;
    }

    public void setMuseumdirectorname(String museumdirectorname) {
        this.museumdirectorname = museumdirectorname;
    }

    public String getMuseumwebsite() {
        return museumwebsite;
    }

    public void setMuseumwebsite(String museumwebsite) {
        this.museumwebsite = museumwebsite;
    }

    

    public void setTicketCollection(Collection<Ticket> ticketCollection) {
        this.ticketCollection = ticketCollection;
    }

   

    public void setRoomCollection(Collection<Room> roomCollection) {
        this.roomCollection = roomCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (museumid != null ? museumid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Museum)) {
            return false;
        }
        Museum other = (Museum) object;
        if ((this.museumid == null && other.museumid != null) || (this.museumid != null && !this.museumid.equals(other.museumid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return museumname;
    }



    
}
