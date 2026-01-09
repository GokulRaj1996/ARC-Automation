package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29077_DashBoard_CrowdFund_E2E_Functionality extends BaseTest {

    @Test(description = "Android_ASA_29077_DashBoard_CrowdFund_E2E_Functionality")

    public void verify_DashBoard_Crowd_E2E_Functionality() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29077_DashBoard_CrowdFund_E2E_Functionality", scriptName);
            new HomePage(driver)
                    .selectProducts("CrowdFund")
                    .Validate_SelectedProducts("CrowdFund")
                    .logout();
            new LoginPage(driver).enterUsername("TestAuto472")
                    .enterPassword("Target@123")
                    .clickLogin().
                    enterOtp();
            new HomePage(driver)
                    .Validate_SelectedProducts("CrowdFund")
                    .verify_Functionality_DashBoard();
                   // .verifyOnNewsViewMoreBtn();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_ASA_29077_DashBoard_CrowdFund_E2E_Functionality", e.getMessage());
            e.printStackTrace();
        }
    }
}
