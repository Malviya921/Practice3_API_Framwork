package workfromhome.Modules;

import java.util.Calendar;
import java.util.Date;
import java.text.SimpleDateFormat;

public class A01Faker {
    public static void main(String[] args) {
        com.github.javafaker.Faker faker = new com.github.javafaker.Faker();

        // both the way are not going to work
        // System.out.println(String.valueOf(faker.date()));
        // System.out.println(faker.date().toString());
        // System.out.println(faker.date());

         System.out.println(faker.date().birthday()); // --> this is not suitable for the most api's

        // we need to convert this date into YYYY-MM-DD format

        Date randomDate = faker.date().birthday();

        // Create a date formatter (SimpleDateFormat)
        // we created the object of the --> SimpleDateFormat

        SimpleDateFormat sdm1 = new SimpleDateFormat();
        SimpleDateFormat sdm2 = new SimpleDateFormat("yyyy-MM-dd");

        // NOTE --> The format() method takes a Date object and returns a formatted String according to the pattern.
        System.out.println(sdm1.format(randomDate)); //prints complete date.
        System.out.println(sdm2.format(randomDate)); // prints only year.

        // NOTE --> here if we use the single object of the faker it still gives us the different dates.
        System.out.println(sdm2.format(faker.date().birthday()));
        System.out.println(sdm2.format(faker.date().birthday()));

//----------------------------------------------------------------------------------------

        // now how to make sure is your checkout date id after your check-in date. in faker.
        // we need to create check-in date first and then need to add a number(random) to it
        // to make sure that the date we are generating is after the check-in date

        // above we have already created the FAKER object.
        // using that we have created a date.
        Date checkindate = faker.date().birthday();

        // now we need to create calendar object OR (Create a Calendar instance)
        //Calendar.getInstance() creates a Calendar object representing the current date and time.
        //Calendar is a helper class in Java that allows you to add/subtract days, months, years, etc. from a Date object.

        Calendar cal = Calendar.getInstance();

        // set the calender to check-in date
        cal.setTime(checkindate);

        // now we need to add a random number to the calendar date ?








































    }
}