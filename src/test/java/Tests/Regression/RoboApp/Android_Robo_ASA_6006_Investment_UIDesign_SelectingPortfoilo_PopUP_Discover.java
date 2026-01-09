package Tests.Regression.RoboApp;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6006_Investment_UIDesign_SelectingPortfoilo_PopUP_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify UIDesign_SelectingPortfoilo_PopUP_Discover (Through SuperApp side menu)")
    public void verify_InvestmentAmount_UIDesign_SelectingPortfoilo_PopUP_Discover() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_UIDesign_SelectingPortfoilo_PopUP_Discover", scriptname);
            new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal()
                    .verify_UI_SelectingPortfolio_PopUp_Discover();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_UIDesign_SelectingPortfoilo_PopUP_Discover", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
