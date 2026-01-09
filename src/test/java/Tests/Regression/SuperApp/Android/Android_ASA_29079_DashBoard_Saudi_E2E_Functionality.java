package Tests.Regression.SuperApp.Android;

import Helper.utils;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29079_DashBoard_Saudi_E2E_Functionality extends BaseTest {

    @Test(description = "ARCD-19423 || Dashboard|| Saudi Market || To verify end to end functionality of Dashboard")

    public void verify_DashBoard_Saudi_E2E_Functionality() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_DashBoard_Saudi_E2E_Functionality", scriptName);
           new TopBar(driver).checkAndDisableLiteMode()
                   .selectProductOption("saudimarket");
            new HomePage(driver)
                    .Validate_SelectedProducts("Saudi")
                    .logout();
            new LoginPage(driver)
                    .enterUsername("TestAuto472")
                    .enterPassword("Target@123")
                    .clickLogin()
                    .enterOtp();
            utils.tapByLocation(driver, 535, 2074);
            new HomePage(driver).Validate_SelectedProducts("Saudi")
                    .verify_Functionality_DashBoard()
                    .total_balanceDisplay();
                   // .verifyLiveMarket_Dashboard()
//                    .verifyOnNewsViewMoreBtn();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verify_DashBoard_Saudi_E2E_Functionality", e.getMessage());


            e.printStackTrace();
        }
    }
}
