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
@Table(name = "COLLECTIONS")
@NamedQueries({
    @NamedQuery(name = "CollectionM.findAll", query = "SELECT c FROM CollectionM c"),
    @NamedQuery(name = "CollectionM.findByCollectionid", query = "SELECT c FROM CollectionM c WHERE c.collectionid = :collectionid"),
    @NamedQuery(name = "CollectionM.findByCollectionname", query = "SELECT c FROM CollectionM c WHERE c.collectionname = :collectionname"),
    @NamedQuery(name = "CollectionM.findByCenturycollection", query = "SELECT c FROM CollectionM c WHERE c.centurycollection = :centurycollection"),
    @NamedQuery(name = "CollectionM.findByObservationcollection", query = "SELECT c FROM CollectionM c WHERE c.observationcollection = :observationcollection")})
public class CollectionM implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "collection_seq")
    @jakarta.persistence.SequenceGenerator(
            name = "collection_seq",
            sequenceName = "SEQ_COLLECTIONS", 
            allocationSize = 1
    )
    @Column(name = "COLLECTIONID")
    private Long collectionid;
    @Basic(optional = false)
    @Column(name = "COLLECTIONNAME")
    private String collectionname;
    @Column(name = "CENTURYCOLLECTION")
    private String centurycollection;
    @Column(name = "OBSERVATIONCOLLECTION")
    private String observationcollection;
    @JoinColumn(name = "ROOMID", referencedColumnName = "ROOMID")
    @ManyToOne(optional = false)
    private Room roomid;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "collectionid")
    private Collection<Species> speciesCollection;

    public CollectionM() {
    }

    public CollectionM(String collectionname, String centurycollection, String observationcollection, Room roomid) {
        this.collectionname = collectionname;
        this.centurycollection = centurycollection;
        this.observationcollection = observationcollection;
        this.roomid = roomid;
    }
    

    public CollectionM(Long collectionid) {
        this.collectionid = collectionid;
    }

    public CollectionM(Long collectionid, String collectionname) {
        this.collectionid = collectionid;
        this.collectionname = collectionname;
    }

    public Long getCollectionid() {
        return collectionid;
    }

    public void setCollectionid(Long collectionid) {
        this.collectionid = collectionid;
    }

    public String getCollectionname() {
        return collectionname;
    }

    public void setCollectionname(String collectionname) {
        this.collectionname = collectionname;
    }

    public String getCenturycollection() {
        return centurycollection;
    }

    public void setCenturycollection(String centurycollection) {
        this.centurycollection = centurycollection;
    }

    public String getObservationcollection() {
        return observationcollection;
    }

    public void setObservationcollection(String observationcollection) {
        this.observationcollection = observationcollection;
    }

    public Room getRoomid() {
        return roomid;
    }

    public void setRoomid(Room roomid) {
        this.roomid = roomid;
    }

 

    public void setSpeciesCollection(Collection<Species> speciesCollection) {
        this.speciesCollection = speciesCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (collectionid != null ? collectionid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CollectionM)) {
            return false;
        }
        CollectionM other = (CollectionM) object;
        if ((this.collectionid == null && other.collectionid != null) || (this.collectionid != null && !this.collectionid.equals(other.collectionid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Collections[ collectionid=" + collectionid + " ]";
    }
    
}
