package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_435_443_SuperApp_Web_AllHoldingDetails extends BaseTestWeb {
    @Test
    public void asw560AddHoldingtoWatchList() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_435_443_SuperApp_Web_AllHoldingDetails",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.clickSaudiPortFolios();
            portFolioSdetailsPage.validateSaudiMarketAllHoldingDetails();
            portFolioSdetailsPage.validateSaudiMarketFirstPortfolioHoldingDetails();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_435_443_SuperApp_Web_AllHoldingDetails",
                    "Error on ASW_435_443_SuperApp_Web_AllHoldingDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
