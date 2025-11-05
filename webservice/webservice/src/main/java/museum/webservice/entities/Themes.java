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

/**
 *
 * @author Justin PC
 */
@Entity
@Table(name = "THEMES")
@NamedQueries({
    @NamedQuery(name = "Themes.findAll", query = "SELECT t FROM Themes t"),
    @NamedQuery(name = "Themes.findByThemeid", query = "SELECT t FROM Themes t WHERE t.themeid = :themeid"),
    @NamedQuery(name = "Themes.findByThemename", query = "SELECT t FROM Themes t WHERE t.themename = :themename"),
    @NamedQuery(name = "Themes.findByCharacteristictheme", query = "SELECT t FROM Themes t WHERE t.characteristictheme = :characteristictheme"),
    @NamedQuery(name = "Themes.findByEratheme", query = "SELECT t FROM Themes t WHERE t.eratheme = :eratheme")})
public class Themes implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "THEMEID")
    private Long themeid;
    @Column(name = "THEMENAME")
    private String themename;
    @Column(name = "CHARACTERISTICTHEME")
    private String characteristictheme;
    @Column(name = "ERATHEME")
    private String eratheme;
    @JoinColumn(name = "ROOMID", referencedColumnName = "ROOMID")
    @ManyToOne(optional = false)
    private Room roomid;

    public Themes() {
    }

    public Themes(String themename, String characteristictheme, String eratheme, Room roomid) {
        this.themename = themename;
        this.characteristictheme = characteristictheme;
        this.eratheme = eratheme;
        this.roomid = roomid;
    }
    

    public Themes(Long themeid) {
        this.themeid = themeid;
    }

    public Long getThemeid() {
        return themeid;
    }

    public void setThemeid(Long themeid) {
        this.themeid = themeid;
    }

    public String getThemename() {
        return themename;
    }

    public void setThemename(String themename) {
        this.themename = themename;
    }

    public String getCharacteristictheme() {
        return characteristictheme;
    }

    public void setCharacteristictheme(String characteristictheme) {
        this.characteristictheme = characteristictheme;
    }

    public String getEratheme() {
        return eratheme;
    }

    public void setEratheme(String eratheme) {
        this.eratheme = eratheme;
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
        hash += (themeid != null ? themeid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Themes)) {
            return false;
        }
        Themes other = (Themes) object;
        if ((this.themeid == null && other.themeid != null) || (this.themeid != null && !this.themeid.equals(other.themeid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "appmuseum.entities.Themes[ themeid=" + themeid + " ]";
    }
    
}
