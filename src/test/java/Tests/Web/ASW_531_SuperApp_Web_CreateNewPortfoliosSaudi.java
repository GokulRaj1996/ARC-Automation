package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_531_SuperApp_Web_CreateNewPortfoliosSaudi extends BaseTestWeb {
    @Test(priority = 1)
    public void asw560AddHoldingtoWatchList() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_531_532_SuperApp_Web_CreateNewPortfoliosSaudi",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.clickSaudiPortFolios();
            portFoliosPage.clickNewPortFolioButton();
            createPortFoliosPage.validateSaudiIsDefaultSelected();
            createPortFoliosPage.selectInvestMentFunds();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_531_532_SuperApp_Web_CreateNewPortfoliosSaudi",
                    "Error on ASW_531_SuperApp_Web_CreateNewPortfoliosSaudi: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
