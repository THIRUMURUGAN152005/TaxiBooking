public class Booking {

    int bookingid;
    int customerid;
    int pickuptime;
    int droptime;
    int amount;
    char from;
    char to;

    public Booking(int bookingid, int customerid, char from, char to, int pickuptime, int droptime, int amount) {
        this.bookingid = bookingid;
        this.customerid = customerid;
        this.from = from;
        this.to = to;
        this.pickuptime = pickuptime;
        this.droptime = droptime;
        this.amount = amount;
    }
}
