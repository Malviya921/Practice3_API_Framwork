package workfromhome.Assertions;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

public class AssertActions {
    // common methods we are going to use

    //Term	Meaning
    //Method Parameters	Variable names in the method definition
    //Arguments	Actual values passed when calling the method

    // we are going to create different methods with parameters which may include the (overloaded methods) which can take
    // different arguments as inputs and in the body we define the action(assertions) we are doing.


    // assertions of testNG
    public void varifyingResponseBody(String actual ,String expected ,String description){
        assertEquals(actual,expected,description);
    };


    public void varifyingResponseBody(int actual, int expected, String description){
        assertEquals(actual,expected,description);
    };


    public void verifyStatusCode(Response response,Integer expected){
        assertEquals(response.getStatusCode(),expected);
    };

}
