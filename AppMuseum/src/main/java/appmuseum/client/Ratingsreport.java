package appmuseum.client;

import java.util.Date;

public class Ratingsreport {

    private Long ratingreportid;
    private Date generatedate;
    private String reprtratingtype;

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
    
}
