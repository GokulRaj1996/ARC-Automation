package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7547_Validate_LongPressPortfolio extends BaseTest {
@Test(description = "ASA_7547_Validate_LongPressPortfolio")
    public void verify_Validate_LongPressPortfolio()
{
    String scriptName=this.getClass().getSimpleName();
    try {
        ReportManager.CreateResultFile("Validate_LongPressPortfolio",scriptName);
        new Footer(driver).clickOnDiscover();
        new GoToMashorah_Portfolio(driver)
                .clickOnGotoMashorah()
                .verify_DraftPolio()
                .verify_Archived_Portfolio()
                .verify_WaitingForFunds_Portfolio()
                .verify_ActivePortfolio()
                .verify_Virtual_Portfolio();
        Report.ReportManager.navigatetoHome();
        ReportManager.TestCaseExecutiveSummary();



    } catch (Exception e) {
        ReportManager.LogResult("micFail","Error on Validate_LongPressPortfolio\n:",e.getMessage());
        e.printStackTrace();
    }
}

}
