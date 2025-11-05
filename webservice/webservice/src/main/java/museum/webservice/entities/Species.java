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
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "SPECIES")
@NamedQueries({
    @NamedQuery(name = "Species.findAll", query = "SELECT s FROM Species s"),
    @NamedQuery(name = "Species.findBySpecieid", query = "SELECT s FROM Species s WHERE s.specieid = :specieid"),
    @NamedQuery(name = "Species.findByNamescientificspecie", query = "SELECT s FROM Species s WHERE s.namescientificspecie = :namescientificspecie"),
    @NamedQuery(name = "Species.findByNamecommonspecie", query = "SELECT s FROM Species s WHERE s.namecommonspecie = :namecommonspecie"),
    @NamedQuery(name = "Species.findByDateextinctionspecie", query = "SELECT s FROM Species s WHERE s.dateextinctionspecie = :dateextinctionspecie"),
    @NamedQuery(name = "Species.findByEraspecie", query = "SELECT s FROM Species s WHERE s.eraspecie = :eraspecie"),
    @NamedQuery(name = "Species.findBySpeciewight", query = "SELECT s FROM Species s WHERE s.speciewight = :speciewight"),
    @NamedQuery(name = "Species.findBySpeciesize", query = "SELECT s FROM Species s WHERE s.speciesize = :speciesize"),
    @NamedQuery(name = "Species.findBySpeciecharacteristic", query = "SELECT s FROM Species s WHERE s.speciecharacteristic = :speciecharacteristic")})
public class Species implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "SPECIEID")
    private Long specieid;
    @Column(name = "NAMESCIENTIFICSPECIE")
    private String namescientificspecie;
    @Column(name = "NAMECOMMONSPECIE")
    private String namecommonspecie;
    @Column(name = "DATEEXTINCTIONSPECIE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateextinctionspecie;
    @Column(name = "ERASPECIE")
    private String eraspecie;
    @Column(name = "SPECIEWIGHT")
    private Long speciewight;
    @Column(name = "SPECIESIZE")
    private Long speciesize;
    @Column(name = "SPECIECHARACTERISTIC")
    private String speciecharacteristic;
    @JoinColumn(name = "COLLECTIONID", referencedColumnName = "COLLECTIONID")
    @ManyToOne(optional = false)
    private CollectionM collectionid;

    public Species() {
    }

    public Species(String namescientificspecie, String namecommonspecie, String eraspecie, Long speciewight, Long speciesize, String speciecharacteristic) {
        this.namescientificspecie = namescientificspecie;
        this.namecommonspecie = namecommonspecie;
        this.eraspecie = eraspecie;
        this.speciewight = speciewight;
        this.speciesize = speciesize;
        this.speciecharacteristic = speciecharacteristic;
    }

    public Species(Long specieid) {
        this.specieid = specieid;
    }

    public Long getSpecieid() {
        return specieid;
    }

    public void setSpecieid(Long specieid) {
        this.specieid = specieid;
    }

    public String getNamescientificspecie() {
        return namescientificspecie;
    }

    public void setNamescientificspecie(String namescientificspecie) {
        this.namescientificspecie = namescientificspecie;
    }

    public String getNamecommonspecie() {
        return namecommonspecie;
    }

    public void setNamecommonspecie(String namecommonspecie) {
        this.namecommonspecie = namecommonspecie;
    }

    public Date getDateextinctionspecie() {
        return dateextinctionspecie;
    }

    public void setDateextinctionspecie(Date dateextinctionspecie) {
        this.dateextinctionspecie = dateextinctionspecie;
    }

    public String getEraspecie() {
        return eraspecie;
    }

    public void setEraspecie(String eraspecie) {
        this.eraspecie = eraspecie;
    }

    public Long getSpeciewight() {
        return speciewight;
    }

    public void setSpeciewight(Long speciewight) {
        this.speciewight = speciewight;
    }

    public Long getSpeciesize() {
        return speciesize;
    }

    public void setSpeciesize(Long speciesize) {
        this.speciesize = speciesize;
    }

    public String getSpeciecharacteristic() {
        return speciecharacteristic;
    }

    public void setSpeciecharacteristic(String speciecharacteristic) {
        this.speciecharacteristic = speciecharacteristic;
    }

    public CollectionM getCollectionid() {
        return collectionid;
    }

    public void setCollectionid(CollectionM collectionid) {
        this.collectionid = collectionid;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (specieid != null ? specieid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Species)) {
            return false;
        }
        Species other = (Species) object;
        if ((this.specieid == null && other.specieid != null) || (this.specieid != null && !this.specieid.equals(other.specieid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Species[ specieid=" + specieid + " ]";
    }
    
}
