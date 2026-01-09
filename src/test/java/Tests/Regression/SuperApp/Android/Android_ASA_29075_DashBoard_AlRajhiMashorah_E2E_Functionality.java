package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29075_DashBoard_AlRajhiMashorah_E2E_Functionality extends BaseTest {
    ReportManager ReportManager;
    @Test(description = "Android_ASA_29075_DashBoard_AlRajhiMashorah_E2E_Functionality")

    public void verify_DashBoard_AlRajhiMashorah_E2E_Functionality() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29075_DashBoard_AlRajhiMashorah_E2E_Functionality", scriptName);
            new HomePage(driver).selectProducts("Al Rajhi Mashorah")
                    .Validate_SelectedProducts("Al Rajhi Mashorah")
                    .logout();
            new LoginPage(driver)
                    .enterUsername("TestAuto472")
                    .enterPassword("Target@123")
                    .clickLogin()
                    .enterOtp();
            new HomePage(driver).Validate_SelectedProducts("Al Rajhi Mashorah")
                 //   .verify_Functionality_DashBoard()
                    .total_balanceDisplay();
            //ToDO: AlRajhi Masjorah Down,once its Up Uncomment following methods
                   // .verifyLiveMarket_Dashboard()
                    //.verifyOnNewsViewMoreBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Android_ASA_29075_DashBoard_AlRajhiMashorah_E2E_Functionality", "functionalit");
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_ASA_29075_DashBoard_AlRajhiMashorah_E2E_Functionality", e.getMessage());


            e.printStackTrace();
        }
    }
}
