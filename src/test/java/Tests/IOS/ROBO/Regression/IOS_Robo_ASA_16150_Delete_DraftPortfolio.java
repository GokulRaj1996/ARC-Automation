package Tests.IOS.ROBO.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.ROBO.Regression.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_16150_Delete_DraftPortfolio extends BaseTest {
    @Test(description = "ASA_7545_Delete_DraftPortfolio")
    public void verify_Delete_Portfolio() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Delete_Portfolio", scriptName);
            new Footer(driver)
                    .clickOnDiscover();
            ReportManager.clickGotit();
            new GoToMashorah_Portfolio(driver)
                    .clickOnGotoMashorah();
            new GoToMashorah_Portfolio(driver)
                    .click_DeletePortfolio(170,590);
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Delete_Portfolio/n:", e.getMessage());
            e.printStackTrace();
        }
    }
}
