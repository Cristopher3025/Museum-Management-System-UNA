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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "REVIEWSROOMS")
@NamedQueries({
    @NamedQuery(name = "Reviewsrooms.findAll", query = "SELECT r FROM Reviewsrooms r"),
    @NamedQuery(name = "Reviewsrooms.findByReviewromid", query = "SELECT r FROM Reviewsrooms r WHERE r.reviewromid = :reviewromid"),
    @NamedQuery(name = "Reviewsrooms.findByReview", query = "SELECT r FROM Reviewsrooms r WHERE r.review = :review"),
    @NamedQuery(name = "Reviewsrooms.findByObservationroom", query = "SELECT r FROM Reviewsrooms r WHERE r.observationroom = :observationroom"),
    @NamedQuery(name = "Reviewsrooms.findByDateroom", query = "SELECT r FROM Reviewsrooms r WHERE r.dateroom = :dateroom")})
public class Reviewsrooms implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reviewrooms_seq")
    @SequenceGenerator(name = "reviewrooms_seq", sequenceName = "reviewrooms_seq", allocationSize = 1)
    @Column(name = "REVIEWROMID")
    private Long reviewromid;
    @Column(name = "REVIEW")
    private Long review;
    @Column(name = "OBSERVATIONROOM")
    private String observationroom;
    @Column(name = "DATEROOM")
    private String dateroom;
    @JoinColumn(name = "ROOMID", referencedColumnName = "ROOMID")
    @ManyToOne(optional = false)
    private Room roomid;

    public Reviewsrooms() {
    }

    public Reviewsrooms(Long review, String observationroom, String dateroom, Room roomid) {
        this.review = review;
        this.observationroom = observationroom;
        this.dateroom = dateroom;
        this.roomid = roomid;
    }
    

    public Reviewsrooms(Long reviewromid) {
        this.reviewromid = reviewromid;
    }

    public Long getReviewromid() {
        return reviewromid;
    }

    public void setReviewromid(Long reviewromid) {
        this.reviewromid = reviewromid;
    }

    public Long getReview() {
        return review;
    }

    public void setReview(Long review) {
        this.review = review;
    }

    public String getObservationroom() {
        return observationroom;
    }

    public void setObservationroom(String observationroom) {
        this.observationroom = observationroom;
    }

    public String getDateroom() {
        return dateroom;
    }

    public void setDateroom(String dateroom) {
        this.dateroom = dateroom;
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
        hash += (reviewromid != null ? reviewromid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Reviewsrooms)) {
            return false;
        }
        Reviewsrooms other = (Reviewsrooms) object;
        if ((this.reviewromid == null && other.reviewromid != null) || (this.reviewromid != null && !this.reviewromid.equals(other.reviewromid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Reviewsrooms[ reviewromid=" + reviewromid + " ]";
    }
    
}
