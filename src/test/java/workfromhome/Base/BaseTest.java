package workfromhome.Base;


import com.google.gson.annotations.JsonAdapter;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.internal.RequestSpecificationImpl;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeTest;
import workfromhome.Assertions.AssertActions;
import workfromhome.Modules.PayloadManager;

import static io.restassured.RestAssured.given;
import static workfromhome.EndPoints.ApiConstants.AUTH_URL;
import static workfromhome.EndPoints.ApiConstants.BASE_URL;

public class BaseTest {

    // it is common for all the test cases.
    // We are creating(declaring) reference variables for different classes that are required while writing our test cases.
    // OR - “We are declaring reference variables for the common classes required across test cases.”


    public RequestSpecification requestSpecification;
    public Response response;
    public ValidatableResponse validatableResponse;
    public AssertActions assertActions;
    public PayloadManager payloadManager;
    public JsonPath jsonPath;


    // now we need to crate a method and set the base uri

    @BeforeTest
    public void SetUp(){
        payloadManager = new PayloadManager();
        assertActions = new AssertActions();

        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .addHeader("Content-Type", "application/json")
                .build().log().all();


//        earlier we used the RequestSpecification like below
//        requestSpecification = RestAssured.given()
//                .baseUri(BASE_URL)
//                .contentType(Content-Type.JSON)
//                .log().all();

        // this is the method which is going to set our Base_URi
    }


//    @BeforeTest
      public String GetToken(){
        // here we are going to create a token.
          String payload = payloadManager.setTokenPayload();
          requestSpecification = RestAssured
                  .given()
                  .baseUri(BASE_URL)
                  .basePath(AUTH_URL)
                  .contentType(ContentType.JSON)
                  .body(payload);

          response = requestSpecification.when().post();

          String token = payloadManager.getTokenfromJson(response.asString());
          return token;

    }


}
