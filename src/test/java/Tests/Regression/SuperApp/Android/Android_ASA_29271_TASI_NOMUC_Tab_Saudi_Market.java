package Tests.Regression.SuperApp.Android;

//import Pages.Superapp.Android.*;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import com.fasterxml.jackson.databind.ser.Serializers;
import org.testng.annotations.Test;

public class Android_ASA_29271_TASI_NOMUC_Tab_Saudi_Market extends BaseTest {
    @Test(description = "Saudi Market||To verify Place Buy Market Order Functionality || Android")
    public void verifySellMarketOrderMarketWindowsFunctionality() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29271_To_validate_functionality_of_Sell_Order", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("saudi market");
            new HomePage(driver).clickOnTasi();
            new MarketsPage(driver).verifyAllDayGraphFields();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
