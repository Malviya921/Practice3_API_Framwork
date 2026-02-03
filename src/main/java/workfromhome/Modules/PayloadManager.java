package workfromhome.Modules;
 import com.github.javafaker.Faker;
import com.google.gson.Gson;
import workfromhome.Pojos.*;

 import java.text.SimpleDateFormat;

public class PayloadManager {

    // This class is responsible for handling POJO classes and converting them into JSON strings (Serialization).
   // It will also use reference POJO classes to store the API response through Deserialization.

    // basically we are going to do all the work here in folders structure
    // and use this ready-made function in our main test.

    Gson gson;

    public String BookingPayloadAsString() {
        // here we have created a String return type function
        // If we call this function, it will return the String payload.
        // imported the class
        // created the object of the Booking class(POJO)
        // assigned the values for the payload.

        Booking booking = new Booking();
        booking.setFirstname("James");
        booking.setLastname("Brown");
        booking.setTotalprice(111);
        booking.setDepositpaid(true);

        BookingDates bookingdates = new BookingDates();
        bookingdates.setCheckin("2024-02-01");
        bookingdates.setCheckout("2024-02-01");

        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");

     //   System.out.println(booking);  // this will just give use the ClassName@memoryHash (default toString())

        // Serialization.
        gson = new Gson();
        String payload = gson.toJson(booking);
        System.out.println(payload);
        return payload;
    }


//-------------------------------------------------------------------------------------

    public String createPayloadBookingAsStringFaker(){
        // another function which will give use payload but with the random data using the java faker

        //same step as above but with the faker data, for that we wil create a faker object

        Faker faker = new Faker();

        Booking booking = new Booking();
        booking.setFirstname(faker.name().firstName());
        booking.setLastname(faker.name().lastName());
        booking.setTotalprice(faker.random().nextInt(999));
        booking.setDepositpaid(true);

        BookingDates bookingDates = new BookingDates();
        SimpleDateFormat sm = new SimpleDateFormat("yyyy-MM-dd");
        // The format() method takes a Date object and returns a formatted String according to the pattern.
        bookingDates.setCheckin(sm.format(faker.date().birthday()));
        bookingDates.setCheckout(sm.format(faker.date().birthday()));

        booking.setBookingdates(bookingDates);
        booking.setAdditionalneeds("Breakfast");

        System.out.println(booking);

        gson = new Gson();
        System.out.println(gson.toJson(booking));

//     this is a function(return type) which is going to return booking data as string(which we are going to feed into our test cases).
//        return booking; // we can not do this, booking is an object not a String so, but we need String.
        // So this is going to work
       // return gson.toJson(booking);

        // or we can store the string into a string reference and then return that reference

        String Payload = gson.toJson(booking);

        return Payload;
    }

    //----------------------------------------------------------------
    // fn. to handle the booking  (deserialization)

    public BookingResponse bookingResponseJava(String responseString){
        BookingResponse bookingResponse = gson.fromJson(responseString,BookingResponse.class);
        return bookingResponse;
    }

//--------------------------------------------------------------------
    // for setting the token to payload (Serialization)
    public String setTokenPayload(){
        Token token = new Token();
        token.setUsername("admin");
        token.setPassword("password123");

        gson = new Gson();
        String payload = gson.toJson(token);
        System.out.println("payload for the token is " + payload);
        return payload;
    }

    //-------------------------------------

    // for handling the response from create token request (deserialization)
    public String getTokenfromJson(String responseString){
        TokenResponse tokenResponse = gson.fromJson(responseString, TokenResponse.class);
        return tokenResponse.getToken();
    }
//------------------------------------------------
    // GET A BOOKING (deserialization)
    public Booking getBookingResponse (String responseString){
        Booking booking = gson.fromJson(responseString,Booking.class);
        return booking;
    }


//-------------------------------
    // (serialization)

    public String FullBodyForPut (){
        Booking booking = new Booking();
        booking.setFirstname("prince");
        booking.setLastname("saini");
        booking.setTotalprice(112);
        booking.setDepositpaid(true);

        BookingDates bookingdates = new BookingDates();
        bookingdates.setCheckin("2024-02-01");
        bookingdates.setCheckout("2024-02-01");
        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");
        return gson.toJson(booking);
    }

}
