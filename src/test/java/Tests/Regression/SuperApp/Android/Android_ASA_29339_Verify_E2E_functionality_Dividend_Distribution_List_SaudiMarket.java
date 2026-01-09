package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.DividendPage;
import Pages.Superapp.Android.TopBar;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29339_Verify_E2E_functionality_Dividend_Distribution_List_SaudiMarket extends BaseTest
{
    Report.ReportManager ReportManager;
    String scriptname = this.getClass().getSimpleName();
    @Test()
    public void To_Verify_E2E_DDL() {
        try {

            ReportManager.CreateResultFile("Android_ASA_29157_To_validate_functionality_of_Buy", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new DiscoverPage(driver).Click_DiscoverTab()
                    .clickOnSaudiMarketTab()
                    .clickonSaudiMarketViewMoreBtn();
            new DividendPage(driver).clickOnDDL_Calculator()
                    .clickOnDDL_Filter();
//            new DiscoverPage(driver).xyCoordinates_IF();
//            new DividendPage(driver).verifyErrorMessage();
//            new DiscoverPage(driver).xyCoordinates_Up();
            new DividendPage(driver)
                    .clickOnDDL_List()
                    .Verify_DDL_functionality()
                    .EnterQuantity("1");

            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Buy_Order", "To_validate_functionality_of_Buy_Order");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Buy_Order", "Error on validate_functionality_of_Buy_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
