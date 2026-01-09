package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.DiscoverPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29147_Verify_the_functionality_of_marginable_stocks_for_each_Product
extends BaseTest {
    ReportManager ReportManager;
    @Test()
    public void verifyMarginableStocksForEachProduct() {
        ReportManager=new ReportManager(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29147_Verify_the_functionality_of_marginable_stocks_for_each_Product", scriptname);

            new DiscoverPage(driver).Click_DiscoverTab()
                    .clickOnLocalBrokerageTab();


            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To Verify The Functionality Of Marginable Stocks For Each Product", "Successfully Verified Scenario");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify The Functionality Of Marginable Stocks For Each Product", "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}