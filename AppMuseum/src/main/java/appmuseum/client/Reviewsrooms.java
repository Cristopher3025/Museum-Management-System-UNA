package appmuseum.client;

public class Reviewsrooms {

    private Long reviewromid;
    private Long review;
    private String observationroom;
    private String dateroom;
    private Room roomid;

    public Reviewsrooms(Long review, String observationroom, String dateroom, Room roomid) {
        this.review = review;
        this.observationroom = observationroom;
        this.dateroom = dateroom;
        this.roomid = roomid;
    }

    public Long getReviewromid() {
        return reviewromid;
    }

    public void setReviewromid(Long reviewromid) {
        this.reviewromid = reviewromid;
    }

    public Long getReview() {
        return review;
    }

    public void setReview(Long review) {
        this.review = review;
    }

    public String getObservationroom() {
        return observationroom;
    }

    public void setObservationroom(String observationroom) {
        this.observationroom = observationroom;
    }

    public String getDateroom() {
        return dateroom;
    }

    public void setDateroom(String dateroom) {
        this.dateroom = dateroom;
    }

    public Room getRoomid() {
        return roomid;
    }

    public void setRoomid(Room roomid) {
        this.roomid = roomid;
    }

}
