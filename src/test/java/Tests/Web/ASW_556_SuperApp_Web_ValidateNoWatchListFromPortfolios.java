package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_556_SuperApp_Web_ValidateNoWatchListFromPortfolios extends BaseTestWeb {
    @Test(priority = 1)
    public void asw560AddHoldingtoWatchList() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_556_SuperApp_Web_ValidateNoWatchListFromPortfolios",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.clickSaudiPortFolios();
            portFoliosPage.clickSaudiPortFoliosThreeDot();
            portFoliosPage.clickAddHoldingToWatchList();
            portFoliosPage.validateAddWatchListPopupWhenNoHolding();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_556_SuperApp_Web_ValidateNoWatchListFromPortfolios",
                    "Error on ASW_556_SuperApp_Web_ValidateNoWatchListFromPortfolios: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
