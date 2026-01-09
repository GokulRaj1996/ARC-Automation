package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MySuitabilityPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17832_Invest_Update_Suitability extends BaseTest {

    @Test(description = "IOS_ASA_17832_Invest_Update_Suitability")
    public void verifySuitability() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("IOS_ASA_17832_Invest_Update_Suitability", scriptname);
            //new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnInvestmentFundTab()
                    .clickOnMySuitabilityBtn();
            new MySuitabilityPage(driver)
                    .editQuestions()
                    .verifySuccessTxt();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "IOS_ASA_17832_Invest_Update_Suitability",
                    "Error on IOS_ASA_17832_Invest_Update_Suitability: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
