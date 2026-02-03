package workfromhome.Tests.vwoDDT;

import com.aventstack.extentreports.gherkin.model.ScenarioOutline;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;
import workfromhome.Utils.UtilsExcel;

public class vwoLoginDdt {
    RequestSpecification request;
    Response response;
    ValidatableResponse validatableResponse;

    @Test(dataProvider = "getData",dataProviderClass = UtilsExcel.class)
    public void vwoLogin(String username, String password){
        System.out.println("data from Xlsx for DDT");
        System.out.println(username);
        System.out.println(password);

    }

}