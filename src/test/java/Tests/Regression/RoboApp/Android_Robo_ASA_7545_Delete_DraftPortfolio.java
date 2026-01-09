package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7545_Delete_DraftPortfolio extends BaseTest {
    @Test(description = "ASA_7545_Delete_DraftPortfolio")
    public void verify_Delete_Portfolio() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Delete_Portfolio", scriptName);
            new Footer(driver)
                    .clickOnDiscover();
            new GoToMashorah_Portfolio(driver)
                    .clickOnGotoMashorah();
            new GoToMashorah_Portfolio(driver)
                    .click_DeletePortfolio();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Delete_Portfolio/n:", e.getMessage());
            e.printStackTrace();
        }
    }
}
