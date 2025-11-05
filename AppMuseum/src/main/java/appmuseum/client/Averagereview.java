package appmuseum.client;

public class Averagereview {
     
    private Long avergarereviewid;
    private Long averagereview;
    private Long reviewtotal;
    private Room roomid;

    public Averagereview(Long avergarereviewid) {
        this.avergarereviewid = avergarereviewid;
    }

    public Long getAvergarereviewid() {
        return avergarereviewid;
    }

    public void setAvergarereviewid(Long avergarereviewid) {
        this.avergarereviewid = avergarereviewid;
    }

    public Long getAveragereview() {
        return averagereview;
    }

    public void setAveragereview(Long averagereview) {
        this.averagereview = averagereview;
    }

    public Long getReviewtotal() {
        return reviewtotal;
    }

    public void setReviewtotal(Long reviewtotal) {
        this.reviewtotal = reviewtotal;
    }

    public Room getRoomid() {
        return roomid;
    }

    public void setRoomid(Room roomid) {
        this.roomid = roomid;
    }
    
    
}
