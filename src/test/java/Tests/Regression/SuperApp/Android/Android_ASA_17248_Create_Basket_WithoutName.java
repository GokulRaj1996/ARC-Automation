package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.SaudiMarketOrders;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17248_Create_Basket_WithoutName extends BaseTest {

    SuperAppLogin superapplogin;
    SaudiMarketOrders saudiMarketOrders;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void Verify_Create_Basket_WithoutName() {
        superapplogin = new SuperAppLogin(driver);
        saudiMarketOrders = new SaudiMarketOrders(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17247_CreateBasketWithoutName", scriptname);
            saudiMarketOrders.createBasketWithoutName("");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Create_Basket_WithoutName",
                    "Error on Verify_Create_Basket_WithoutName: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}