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
@Table(name = "COMMISSIONREPORTS")
@NamedQueries({
    @NamedQuery(name = "Commissionreports.findAll", query = "SELECT c FROM Commissionreports c"),
    @NamedQuery(name = "Commissionreports.findByCommisionreportid", query = "SELECT c FROM Commissionreports c WHERE c.commisionreportid = :commisionreportid"),
    @NamedQuery(name = "Commissionreports.findByDatestart", query = "SELECT c FROM Commissionreports c WHERE c.datestart = :datestart"),
    @NamedQuery(name = "Commissionreports.findByDatefinish", query = "SELECT c FROM Commissionreports c WHERE c.datefinish = :datefinish"),
    @NamedQuery(name = "Commissionreports.findByCommisiontotalreport", query = "SELECT c FROM Commissionreports c WHERE c.commisiontotalreport = :commisiontotalreport")})
public class Commissionreports implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "commission_seq")
    @SequenceGenerator(name = "commission_seq", sequenceName = "commission_seq", allocationSize = 1)
    @Column(name = "COMMISIONREPORTID")
    private Long commisionreportid;

    @Column(name = "DATESTART")
    @Temporal(TemporalType.TIMESTAMP)
    private Date datestart;
    @Column(name = "DATEFINISH")
    @Temporal(TemporalType.TIMESTAMP)
    private Date datefinish;
    @Column(name = "COMMISIONTOTALREPORT")
    private BigDecimal commisiontotalreport;
    @JoinColumn(name = "CARDID", referencedColumnName = "CARDID")
    @ManyToOne
    private Cards cardid;

    public Commissionreports() {
    }

    public Commissionreports(Date datestart, Date datefinish, BigDecimal commisiontotalreport, Cards cardid) {
        this.datestart = datestart;
        this.datefinish = datefinish;
        this.commisiontotalreport = commisiontotalreport;
        this.cardid = cardid;
    }
    

    public Commissionreports(Long commisionreportid) {
        this.commisionreportid = commisionreportid;
    }

    public Long getCommisionreportid() {
        return commisionreportid;
    }

    public void setCommisionreportid(Long commisionreportid) {
        this.commisionreportid = commisionreportid;
    }

    public Date getDatestart() {
        return datestart;
    }

    public void setDatestart(Date datestart) {
        this.datestart = datestart;
    }

    public Date getDatefinish() {
        return datefinish;
    }

    public void setDatefinish(Date datefinish) {
        this.datefinish = datefinish;
    }

    public BigDecimal getCommisiontotalreport() {
        return commisiontotalreport;
    }

    public void setCommisiontotalreport(BigDecimal commisiontotalreport) {
        this.commisiontotalreport = commisiontotalreport;
    }

    public Cards getCardid() {
        return cardid;
    }

    public void setCardid(Cards cardid) {
        this.cardid = cardid;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (commisionreportid != null ? commisionreportid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Commissionreports)) {
            return false;
        }
        Commissionreports other = (Commissionreports) object;
        if ((this.commisionreportid == null && other.commisionreportid != null) || (this.commisionreportid != null && !this.commisionreportid.equals(other.commisionreportid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Commissionreports[ commisionreportid=" + commisionreportid + " ]";
    }
    
}
