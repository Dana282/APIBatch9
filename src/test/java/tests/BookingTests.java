package tests;

import org.testng.annotations.Test;
import pojos.BookingDates;
import pojos.BookingInfo;

public class BookingTests {
    @Test
   public void verifyCreateBooking(){
        BookingDates bookingDates = new BookingDates();

        BookingInfo bookingInfo = new BookingInfo();
        bookingInfo.setFirstname("Dana");
        bookingInfo.setLastname("Mamatkulova");
        bookingInfo.setTotalprice(111);
        bookingInfo.setDepositpaid(true);
        bookingInfo.setAdditionalneeds("blanket");
        bookingInfo.setBookingDates(bookingDates);
   }
}
