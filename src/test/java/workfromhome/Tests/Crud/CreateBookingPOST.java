package workfromhome.Tests.Crud;

import io.qameta.allure.*;
import io.restassured.RestAssured;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;
import workfromhome.Base.BaseTest;
import workfromhome.EndPoints.ApiConstants;
import workfromhome.Modules.PayloadManager;
import workfromhome.Pojos.BookingResponse;
import workfromhome.Utils.PropertyReader;

import java.util.Properties;

import static org.assertj.core.api.Assertions.*;


public class CreateBookingPOST extends BaseTest {

    // this class Extends Base Test Class
    // here we are going to write the methods(test cases)



//    @Link()
//    @Issue("'_'")
//    @TmsLink("-_-")
    @Owner("Prince")
    @Description("verify that post Request is working Fine")
    @Test
    public void CreateBookingPOST01(){

        requestSpecification.basePath(ApiConstants.CREATE_UPDATE_BOOKING_URL);

        response = RestAssured.given(requestSpecification).when().body(payloadManager.BookingPayloadAsString()).post();

        validatableResponse = response.then().log().all();
        validatableResponse.statusCode(200);


        // now we can apply assertion here
        // Default RestAssured
        validatableResponse.statusCode(200);
        validatableResponse.body("booking.firstname",Matchers.equalTo(PropertyReader.readkey("booking.post.firstname")));


        // we can do deserialization
        BookingResponse bookingResponse = payloadManager.bookingResponseJava(response.asString());
        assertThat(bookingResponse.getBookingid()).isNotNull().isPositive();
        assertThat(bookingResponse.getBooking().getFirstname()).isEqualTo(PropertyReader.readkey("booking.post.firstname"));

        // TestNG Assertions
        Assert.assertEquals(response.getStatusCode(),PropertyReader.readkey2("1"));

    }

}
