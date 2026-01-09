package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_560_SuperApp_Web_ValidateAddToWatchListFromPortfolios extends BaseTestWeb {
    @Test(priority = 1)
    public void asw560AddHoldingtoWatchList() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_560_SuperApp_Web_ValidateAddToWatchListFromPortfolios",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.clickSaudiPortFolios();
            portFoliosPage.clickSaudiPortFoliosThreeDot();
            portFoliosPage.clickAddHoldingToWatchList();
            portFoliosPage.validateAddWatchListPopup();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_560_SuperApp_Web_ValidateAddToWatchListFromPortfolios",
                    "Error on ASW_560_SuperApp_Web_ValidateAddToWatchListFromPortfolios: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
