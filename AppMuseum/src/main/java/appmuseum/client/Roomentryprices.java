package appmuseum.client;

public class Roomentryprices {

    private Long roomentrypriceid;
    private String dayofweek;
    private Long priceroom;
    private Room fkRoomId;

    public Roomentryprices(String dayofweek, Long priceroom, Room fkRoomId) {
        this.dayofweek = dayofweek;
        this.priceroom = priceroom;
        this.fkRoomId = fkRoomId;
    }

    public Long getRoomentrypriceid() {
        return roomentrypriceid;
    }

    public void setRoomentrypriceid(Long roomentrypriceid) {
        this.roomentrypriceid = roomentrypriceid;
    }

    public String getDayofweek() {
        return dayofweek;
    }

    public void setDayofweek(String dayofweek) {
        this.dayofweek = dayofweek;
    }

    public Long getPriceroom() {
        return priceroom;
    }

    public void setPriceroom(Long priceroom) {
        this.priceroom = priceroom;
    }

    public Room getFkRoomId() {
        return fkRoomId;
    }

    public void setFkRoomId(Room fkRoomId) {
        this.fkRoomId = fkRoomId;
    }

}
