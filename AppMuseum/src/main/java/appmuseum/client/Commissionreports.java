package appmuseum.client;

import java.math.BigDecimal;
import java.util.Date;

public class Commissionreports {

    private Long commisionreportid;
    private Date datestart;
    private Date datefinish;
    private BigDecimal commisiontotalreport;
    private Cards cardid; 

    public Commissionreports() {
    }

    public Commissionreports(Date datestart, Date datefinish, BigDecimal commisiontotalreport, Cards cardid) {
        this.datestart = datestart;
        this.datefinish = datefinish;
        this.commisiontotalreport = commisiontotalreport;
        this.cardid = cardid;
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
    } // ✅ implementado correctamente
}
