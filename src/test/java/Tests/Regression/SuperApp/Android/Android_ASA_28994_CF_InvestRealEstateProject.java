package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.CrowdFundsPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28994_CF_InvestRealEstateProject extends BaseTest {
//   CrowdFundsPage crowdFundPage = new CrowdFundsPage(driver);
ReportManager ReportManager;
CrowdFundsPage CrowdFundsPage;
    @Test()
    public void verifyInvestRealEstateProject() {
        ReportManager = new ReportManager(driver);
        CrowdFundsPage = new CrowdFundsPage(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verifyInvestRealEstateProject", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnCrowdFunding()
                    .clickOnFilter()
                    .selectSortType("Default")
                    .clickOnCFProjects();
            CrowdFundsPage.clickOnInvestButton()
                    .enterTheInvestAmount()
                    .selectSourceOfCash("Wallet", 0)
                    .clickOnCFInvestPlaceOrderButton()
                    .clickOnTermsAndCondition()
                    .clickOnCFInvestPlaceOrderConfirmationButton();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
           } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on verifyInvestRealEstateProject", e.getMessage());
        }
    }
}
