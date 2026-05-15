public class Passenger {
    private int passengerId;
    private int bookingId;
    private String name;
    private String passportNumber;
    private String dateOfBirth;
    private String specialRequests;

    public void setBookingId(int booking_id){
        this.bookingId = booking_id ;
    }
    public int getBookingId(){
        return bookingId ;
    }
    public String getName(){
        return name ;
    }
    public String getPassportNumber(){
        return passportNumber ;
    }
    public String getDateOfBirth(){
        return dateOfBirth ;
    }
    public String getSpecialRequests(){
        return specialRequests ;
    }
}
