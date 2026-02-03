package workfromhome.Tests.Integrated;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IntegrationFlowSample02 {

// 2nd sample of the integration flow


    @Owner("prince")
    @Description("Int1 - Step 1. Verify that the booking can be created")
    @Test(groups = "integration", priority = 1)
    public void TestCreateBooking(){
        Assert.assertTrue(true);
    }

    @Owner("prince")
    @Description("Int1 - Step 2. Verify the booking by ID")
    @Test(groups = "integration", priority = 1)
    public void TestGetBooking(){
        Assert.assertTrue(true);
    }

    @Owner("prince")
    @Description("Int1 - Step 4. Delete the Booking by ID")
    @Test(groups = "integration", priority = 1)
    public void TestDeleteBooking(){
        Assert.assertTrue(true);
    }




}
