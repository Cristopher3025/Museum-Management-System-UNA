
package appmuseum.client;

public class Room {
    private Long roomid;
    private String roomname;
    private String roomdescription;
    private Museum museumid;
    
    public Room(){
        
    }

    public Room(String roomname, String roomdescription, Museum museumid) {
        this.roomname = roomname;
        this.roomdescription = roomdescription;
        this.museumid = museumid;
    }

    public Long getRoomid() {
        return roomid;
    }

    public void setRoomid(Long roomid) {
        this.roomid = roomid;
    }

    public String getRoomname() {
        return roomname;
    }

    public void setRoomname(String roomname) {
        this.roomname = roomname;
    }

    public String getRoomdescription() {
        return roomdescription;
    }

    public void setRoomdescription(String roomdescription) {
        this.roomdescription = roomdescription;
    }

    public Museum getMuseumid() {
        return museumid;
    }

    public void setMuseumid(Museum museumid) {
        this.museumid = museumid;
    }
    
    @Override
    public String toString() {
        String name = (roomname != null && !roomname.isBlank()) ? roomname : "Sin nombre";
        String desc = (roomdescription != null && !roomdescription.isBlank()) ? roomdescription : "Sin descripción";
        return name + " - " + desc;
    }

}
