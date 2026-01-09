package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29167_Traders_Mode_Market_Mashora_Check_customer_can_navigate_to_mashora extends BaseTest {
    ReportManager ReportManager;

    @Test()
    public void Android_ASA_29091_29090_Verify_First_Stock_Details__In_Saudi_WatchList() {
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Verify_First_Stock_Details__In_WatchList", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("al rajhi mashorah");
            new MarketsPage(driver).verifyGotoMasorahAndCancel();
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_First_Stock_Details__In_WatchList",
                    "Error on Verify_First_Stock_Details__In_WatchList: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

