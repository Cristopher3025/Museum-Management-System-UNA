package museum.webservice.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;

/**
 * Entidad Cards: define las tarjetas del sistema.
 * Corrige recursión infinita JSON con @JsonIgnore.
 */
@Entity
@Table(name = "CARDS")
@NamedQueries({
    @NamedQuery(name = "Cards.findAll", query = "SELECT c FROM Cards c"),
    @NamedQuery(name = "Cards.findByCardid", query = "SELECT c FROM Cards c WHERE c.cardid = :cardid"),
    @NamedQuery(name = "Cards.findByCardname", query = "SELECT c FROM Cards c WHERE c.cardname = :cardname"),
    @NamedQuery(name = "Cards.findByCardtype", query = "SELECT c FROM Cards c WHERE c.cardtype = :cardtype"),
    @NamedQuery(name = "Cards.findByCardcomision", query = "SELECT c FROM Cards c WHERE c.cardcomision = :cardcomision")
})
public class Cards implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "CARDID")
    private Long cardid;

    @Basic(optional = false)
    @Column(name = "CARDNAME")
    private String cardname;

    @Basic(optional = false)
    @Column(name = "CARDTYPE")
    private String cardtype;

    @Column(name = "CARDCOMISION")
    private BigDecimal cardcomision;

    // 🔒 Ignoramos estas relaciones para evitar el bucle JSON
    @OneToMany(mappedBy = "cardid")
    @JsonIgnore
    private Collection<Commissionreports> commissionreportsCollection;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cardid")
    @JsonIgnore
    private Collection<Ticket> ticketCollection;

    public Cards() {}

    public Cards(String cardname, String cardtype, BigDecimal cardcomision) {
        this.cardname = cardname;
        this.cardtype = cardtype;
        this.cardcomision = cardcomision;
    }

    public Long getCardid() {
        return cardid;
    }

    public void setCardid(Long cardid) {
        this.cardid = cardid;
    }

    public String getCardname() {
        return cardname;
    }

    public void setCardname(String cardname) {
        this.cardname = cardname;
    }

    public String getCardtype() {
        return cardtype;
    }

    public void setCardtype(String cardtype) {
        this.cardtype = cardtype;
    }

    public BigDecimal getCardcomision() {
        return cardcomision;
    }

    public void setCardcomision(BigDecimal cardcomision) {
        this.cardcomision = cardcomision;
    }

    public Collection<Commissionreports> getCommissionreportsCollection() {
        return commissionreportsCollection;
    }

    public void setCommissionreportsCollection(Collection<Commissionreports> commissionreportsCollection) {
        this.commissionreportsCollection = commissionreportsCollection;
    }

    public Collection<Ticket> getTicketCollection() {
        return ticketCollection;
    }

    public void setTicketCollection(Collection<Ticket> ticketCollection) {
        this.ticketCollection = ticketCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (cardid != null ? cardid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Cards)) return false;
        Cards other = (Cards) object;
        return !((this.cardid == null && other.cardid != null) || 
                 (this.cardid != null && !this.cardid.equals(other.cardid)));
    }

    @Override
    public String toString() {
        return cardname + " (" + cardtype + ")";
    }
}
