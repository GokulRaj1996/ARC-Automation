package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_440_SuperApp_Web_SaudiHoldingDetails extends BaseTestWeb {
    @Test(priority = 1)
    public void asw440SaudiHolding() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_440_SuperApp_Web_SaudiHoldingDetails",scriptname);
            landingPage.clickFundsTab();
            Thread.sleep(2000);
            landingPage.clickPortfoliosTab();
            portFoliosPage.validateMarketPlaceFilterButtonOnPortfolios();
            portFoliosPage.clickSaudiPortFolios();
            portFolioSdetailsPage.clickFirstPortFolio();
            portFolioSdetailsPage.validateSaudiMarketFirstPortfolioHoldingDetails();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_440_SuperApp_Web_SaudiHoldingDetails",
                    "Error on ASW_440_SuperApp_Web_SaudiHoldingDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
