package museum.webservice.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "RATINGSREPORT")
@NamedQueries({
    @NamedQuery(name = "Ratingsreport.findAll", query = "SELECT r FROM Ratingsreport r"),
    @NamedQuery(name = "Ratingsreport.findByRatingreportid", query = "SELECT r FROM Ratingsreport r WHERE r.ratingreportid = :ratingreportid"),
    @NamedQuery(name = "Ratingsreport.findByGeneratedate", query = "SELECT r FROM Ratingsreport r WHERE r.generatedate = :generatedate"),
    @NamedQuery(name = "Ratingsreport.findByReprtratingtype", query = "SELECT r FROM Ratingsreport r WHERE r.reprtratingtype = :reprtratingtype")})
public class Ratingsreport implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RATINGREPORTID")
    private Long ratingreportid;
    @Column(name = "GENERATEDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date generatedate;
    @Column(name = "REPRTRATINGTYPE")
    private String reprtratingtype;

    public Ratingsreport() {
    }

    public Ratingsreport(Long ratingreportid) {
        this.ratingreportid = ratingreportid;
    }

    public Long getRatingreportid() {
        return ratingreportid;
    }

    public void setRatingreportid(Long ratingreportid) {
        this.ratingreportid = ratingreportid;
    }

    public Date getGeneratedate() {
        return generatedate;
    }

    public void setGeneratedate(Date generatedate) {
        this.generatedate = generatedate;
    }

    public String getReprtratingtype() {
        return reprtratingtype;
    }

    public void setReprtratingtype(String reprtratingtype) {
        this.reprtratingtype = reprtratingtype;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (ratingreportid != null ? ratingreportid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Ratingsreport)) {
            return false;
        }
        Ratingsreport other = (Ratingsreport) object;
        if ((this.ratingreportid == null && other.ratingreportid != null) || (this.ratingreportid != null && !this.ratingreportid.equals(other.ratingreportid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Ratingsreport[ ratingreportid=" + ratingreportid + " ]";
    }
    
}
