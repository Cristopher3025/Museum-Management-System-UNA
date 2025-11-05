package appmuseum.client;

/**
 * Modelo de datos del cliente para las tarjetas.
 * Se usa en AppMuseum (JavaFX).
 */
public class Cards {

    private Long cardid;
    private String cardname;
    private String cardtype;
    private double cardcomision;

    public Cards() {}

    public Cards(String cardname, String cardtype, double cardcomision) {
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

    public double getCardcomision() {
        return cardcomision;
    }

    public void setCardcomision(double cardcomision) {
        this.cardcomision = cardcomision;
    }

    @Override
    public String toString() {
        String name = (this.cardname != null) ? this.cardname : "Sin nombre";
        String type = (this.cardtype != null) ? this.cardtype : "Sin tipo";
        return name + " (" + type + ")";
    }
}
