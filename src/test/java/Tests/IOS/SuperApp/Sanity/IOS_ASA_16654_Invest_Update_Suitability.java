package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MySuitabilityPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16654_Invest_Update_Suitability extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "IOS_ASA_16654_Invest_Update_Suitability")
    public void updateSuitability() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
        	ReportManager.CreateResultFile("IOS_ASA_16654_Invest_Update_Suitability", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnMySuitabilityBtn();
            new MySuitabilityPage(driver).editQuestions()
                    .verifySuccessTxt();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
        	ReportManager.LogResult("micFail", "IOS_ASA_16654_Invest_Update_Suitability",
                    "Error on IOS_ASA_16654_Invest_Update_Suitability: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
