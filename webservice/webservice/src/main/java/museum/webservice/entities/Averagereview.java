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
@Table(name = "AVERAGEREVIEW")
@NamedQueries({
    @NamedQuery(name = "Averagereview.findAll", query = "SELECT a FROM Averagereview a"),
    @NamedQuery(name = "Averagereview.findByAvergarereviewid", query = "SELECT a FROM Averagereview a WHERE a.avergarereviewid = :avergarereviewid"),
    @NamedQuery(name = "Averagereview.findByAveragereview", query = "SELECT a FROM Averagereview a WHERE a.averagereview = :averagereview"),
    @NamedQuery(name = "Averagereview.findByReviewtotal", query = "SELECT a FROM Averagereview a WHERE a.reviewtotal = :reviewtotal")})
public class Averagereview implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "AVERGAREREVIEWID")
    private Long avergarereviewid;
    @Column(name = "AVERAGEREVIEW")
    private BigInteger averagereview;
    @Column(name = "REVIEWTOTAL")
    private BigInteger reviewtotal;
    @JoinColumn(name = "ROOMID", referencedColumnName = "ROOMID")
    @ManyToOne(optional = false)
    private Room roomid;

    public Averagereview() {
    }

    public Averagereview(Long avergarereviewid) {
        this.avergarereviewid = avergarereviewid;
    }

    public Long getAvergarereviewid() {
        return avergarereviewid;
    }

    public void setAvergarereviewid(Long avergarereviewid) {
        this.avergarereviewid = avergarereviewid;
    }

    public BigInteger getAveragereview() {
        return averagereview;
    }

    public void setAveragereview(BigInteger averagereview) {
        this.averagereview = averagereview;
    }

    public BigInteger getReviewtotal() {
        return reviewtotal;
    }

    public void setReviewtotal(BigInteger reviewtotal) {
        this.reviewtotal = reviewtotal;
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
        hash += (avergarereviewid != null ? avergarereviewid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Averagereview)) {
            return false;
        }
        Averagereview other = (Averagereview) object;
        if ((this.avergarereviewid == null && other.avergarereviewid != null) || (this.avergarereviewid != null && !this.avergarereviewid.equals(other.avergarereviewid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Averagereview[ avergarereviewid=" + avergarereviewid + " ]";
    }
    
}
