package appmuseum.client;

public class Themes {

    private Long themeid;
    private String themename;
    private String characteristictheme;
    private String eratheme;
    private Room roomid;

    public Themes(String themename, String characteristictheme, String eratheme, Room roomid) {
        this.themename = themename;
        this.characteristictheme = characteristictheme;
        this.eratheme = eratheme;
        this.roomid = roomid;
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
    
}
