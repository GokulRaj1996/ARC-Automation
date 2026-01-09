package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.Home_SDK;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6199_ValidatingAIRajhiMashorahPortfolio_CashManagement extends BaseTest {
    @Test(description = "validating AIRajhi Mashorah portfolio in Cash Management")
    public void verify_Validate_Investment_ValidatingChoosingPortfolioDropDown() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Invetement_Validating_AIRajhiMashorahPortfolio_CashManagement", scriptname);
            new Home_SDK(driver).verify_CashManagement_AIRajhiBankAccount();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Invetement_Validating_AIRajhiMashorahPortfolio_CashManagement", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
