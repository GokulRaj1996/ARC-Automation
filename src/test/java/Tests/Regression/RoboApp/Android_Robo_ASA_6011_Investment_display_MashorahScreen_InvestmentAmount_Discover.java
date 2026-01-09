package Tests.Regression.RoboApp;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6011_Investment_display_MashorahScreen_InvestmentAmount_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify_Investment_display_MashorahScreen_InvestmentAmount (Through SuperApp side menu)")
    public void verify_Display_MashorahScreen_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Investment_display_MashorahScreen_InvestmentAmount", scriptname);
            new Footer(driver).clickOnDiscover();
            new GoToMashorah_Portfolio(driver).clickOnGotoMashorah().selectActivePortfolio_LongPress().click_ActivePortfolio_Invest();
            new InvestMyGoal(driver)
                    .verify_LessthanMinimumAmount_ActivePortfolio(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));
           ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Investment_display_MashorahScreen_InvestmentAmount", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
