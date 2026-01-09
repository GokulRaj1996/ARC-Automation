package Tests.IOS.ROBO.Regression;

import Helper.JsonReaderutils;
import Pages.ROBO.Regression.IOS.GoToMashorah_Portfolio;
import Pages.ROBO.Regression.IOS.Home_SDK;
import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6032_Investment_display_MashorahScreen_InvestmentAmount_Discover extends BaseTest {
    @Test(description = " Define & Verify Investment Amount] - To Verify_Investment_display_MashorahScreen_InvestmentAmount (Through SDK)")
    public void verify_Investment_display_MashorahScreen_InvestmentAmount_SDK() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Investment_Display_MashorahScreen_InvestmentAmount_SDK", scriptname);
            ReportManager.CreateResultFile("Verify_InvetementFund_InvalidAmount_Validations", scriptname);
            new Footer(driver).clickOnDiscover();
            new GoToMashorah_Portfolio(driver).selectActivePortfolio_LongPress().click_ActivePortfolio_Invest();
            new InvestMyGoal(driver)
                    .verify_LessthanMinimumAmount_ActivePortfolio(JsonReaderutils.getValueByKey("RoboTestData", "LessThanMinimumAmount_USD"));
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Investment_display_MashorahScreen_InvestmentAmount_SDK", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
