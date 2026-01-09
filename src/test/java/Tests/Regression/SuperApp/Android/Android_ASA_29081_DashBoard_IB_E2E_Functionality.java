package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29081_DashBoard_IB_E2E_Functionality extends BaseTest {

    @Test(description = "ARCD-19464 || Dashboard|| International Brokerage || To verify end to end functionality of Dashboard")

    public void verify_DashBoard_IB_E2E_Functionality() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29081_DashBoard_IB_E2E_Functionality", scriptName);
            new HomePage(driver).selectProducts("International").Validate_SelectedProducts("International")
                    .logout();
            new LoginPage(driver).enterUsername("TestAuto472").enterPassword("Target@123").clickLogin().enterOtp();
            new HomePage(driver).Validate_SelectedProducts("International").verify_Functionality_DashBoard();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_ASA_29081_DashBoard_IB_E2E_Functionality", e.getMessage());


            e.printStackTrace();
        }
    }
}
