package workfromhome.Tests.Integrated;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import workfromhome.Base.BaseTest;
import workfromhome.EndPoints.ApiConstants;
import workfromhome.Pojos.Booking;
import workfromhome.Pojos.BookingResponse;
import workfromhome.Utils.PropertyReader;

import static org.assertj.core.api.Assertions.assertThat;
import static workfromhome.EndPoints.ApiConstants.CREATE_UPDATE_BOOKING_URL;

public class IntegrationFlowRetry extends BaseTest {

    // for the integration flow we need

    // booking Id
    // token

    // create the booking id
    //get/verify the booking id
    // update the booking id
    // delete the booking id

    @Owner("Prince")
    @Description("verify that the Booking can be created")
    @Test(groups = "integration", priority = 1)
    public void TestCreateBookingId(ITestContext iTestContext){
        iTestContext .setAttribute("token",GetToken());

        requestSpecification
                .basePath(CREATE_UPDATE_BOOKING_URL)
                .contentType(ContentType.JSON)
                .body(payloadManager.BookingPayloadAsString());

        response = RestAssured.given(requestSpecification).when().post();

        validatableResponse = response.then().log().all();
        validatableResponse.statusCode(200);

        // now deserialize

        BookingResponse bookingResponse = payloadManager.bookingResponseJava(response.asString());
        assertThat(bookingResponse.getBookingid()).isNotNull();
        assertThat(bookingResponse.getBooking().getFirstname()).isNotNull();
        assertThat(bookingResponse.getBooking().getLastname()).isEqualTo(PropertyReader.readkey("forBrown"));

        // set the bookingId to the itestContext for further use
        iTestContext.setAttribute("bookingid",bookingResponse.getBookingid());

    }

    @Owner("Prince")
    @Description("verify that the Booking exist by booking Id")
    @Test(groups = "integration", priority = 2)
    public void TestVerifyBookingId(ITestContext iTestContext){
        // to verify the booking we need to have the booking id
        Integer id =(Integer) iTestContext.getAttribute("bookingid");

        requestSpecification
                .basePath(ApiConstants.verify_BOOKING_id + id);

        response = RestAssured.given(requestSpecification).when().get();
        validatableResponse = response.then().log().all();
        validatableResponse.statusCode(200);

        Booking booking = payloadManager.getBookingResponse(response.asString());
        assertThat(booking.getFirstname()).isNotNull().isEqualTo(PropertyReader.readkey("booking.get.firstname"));
        assertThat(booking.getLastname()).isNotNull();


    }

    @Owner("Prince")
    @Description("verify the update Booking is working")
    @Test(groups = "integration", priority = 3)
    public void TestUpdateBookingId(ITestContext iTestContext){
        String token=(String) iTestContext.getAttribute("token")  ;
        Integer id= (Integer) iTestContext.getAttribute("bookingid") ;

        requestSpecification.basePath(ApiConstants.verify_BOOKING_id + id);

                response = RestAssured.given(requestSpecification).cookie("token",token)
                .when().body(payloadManager.FullBodyForPut()).put();

                validatableResponse = response.then().log().all();
                validatableResponse.statusCode(200);

                Booking booking = payloadManager.getBookingResponse(response.asString());
                assertThat(booking.getFirstname()).isNotNull().isEqualTo("RAVI");
    }

    @Owner("Prince")
    @Description("verify the update Booking by Booking Id")
    @Test(groups = "integration", priority = 4)
    public void TestVerifyUpdateBookingId(ITestContext iTestContext){
        Integer id =  (Integer) iTestContext.getAttribute("bookingid");
        requestSpecification.basePath(ApiConstants.verify_BOOKING_id + id);

        response = requestSpecification.when().get();
        validatableResponse = response.then().log().all();
        validatableResponse.statusCode(200);
        Booking booking = payloadManager.getBookingResponse(response.asString());
        assertThat(booking.getFirstname()).isNotNull().isEqualTo("SAINI");

    }

    @Owner("Prince")
    @Description("Delete the Booking Id")
    @Test(groups = "integration", priority = 5)
    public void TestDeleteBookingId(ITestContext iTestContext){
        Integer id = (Integer) iTestContext.getAttribute("bookingid");
        String token = (String) iTestContext.getAttribute("token");

        requestSpecification.basePath(ApiConstants.verify_BOOKING_id + id).cookie("token",token);
        response = RestAssured.given(requestSpecification).when().delete();
        validatableResponse = response.then().log().all();
        validatableResponse.statusCode(201);

    }

}
