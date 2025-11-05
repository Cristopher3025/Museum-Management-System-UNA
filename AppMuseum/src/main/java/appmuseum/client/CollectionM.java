package appmuseum.client;

public class CollectionM {

    private Long collectionid;
    private String collectionname;
    private String centurycollection;
    private String observationcollection;
    private Room roomid;

    public CollectionM(String collectionname, String centurycollection, String observationcollection, Room roomid) {
        this.collectionname = collectionname;
        this.centurycollection = centurycollection;
        this.observationcollection = observationcollection;
        this.roomid = roomid;
    }

    public Long getCollectionid() {
        return collectionid;
    }

    public void setCollectionid(Long collectionid) {
        this.collectionid = collectionid;
    }

    public String getCollectionname() {
        return collectionname;
    }

    public void setCollectionname(String collectionname) {
        this.collectionname = collectionname;
    }

    public String getCenturycollection() {
        return centurycollection;
    }

    public void setCenturycollection(String centurycollection) {
        this.centurycollection = centurycollection;
    }

    public String getObservationcollection() {
        return observationcollection;
    }

    public void setObservationcollection(String observationcollection) {
        this.observationcollection = observationcollection;
    }

    public Room getRoomid() {
        return roomid;
    }

    public void setRoomid(Room roomid) {
        this.roomid = roomid;
    }
    
    

}
