package appmuseum.client;

public class Museum {

    private Long museumid;  // Usar Long para coincidir con Spring Boot
    private String museumname;
    private String museumtype;
    private String museumubication;
    private String museumdirectorname;
    private String museumwebsite;

    public Museum() {
    }

    public Museum(String museumname, String museumtype, String museumubication, String museumdirectorname, String museumwebsite) {
        this.museumname = museumname;
        this.museumtype = museumtype;
        this.museumubication = museumubication;
        this.museumdirectorname = museumdirectorname;
        this.museumwebsite = museumwebsite;
    }

    public Long getMuseumid() {
        return museumid;
    }

    public void setMuseumid(Long museumid) {
        this.museumid = museumid;
    }

    public String getMuseumname() {
        return museumname;
    }

    public void setMuseumname(String museumname) {
        this.museumname = museumname;
    }

    public String getMuseumtype() {
        return museumtype;
    }

    public void setMuseumtype(String museumtype) {
        this.museumtype = museumtype;
    }

    public String getMuseumubication() {
        return museumubication;
    }

    public void setMuseumubication(String museumubication) {
        this.museumubication = museumubication;
    }

    public String getMuseumdirectorname() {
        return museumdirectorname;
    }

    public void setMuseumdirectorname(String museumdirectorname) {
        this.museumdirectorname = museumdirectorname;
    }

    public String getMuseumwebsite() {
        return museumwebsite;
    }

    public void setMuseumwebsite(String museumwebsite) {
        this.museumwebsite = museumwebsite;
    }
    
    @Override
    public String toString() {
        String name = (museumname != null && !museumname.isBlank()) ? museumname : "Sin nombre";
        String type = (museumtype != null && !museumtype.isBlank()) ? museumtype : "Sin tipo";
        return name + " (" + type + ")";
    }

}
