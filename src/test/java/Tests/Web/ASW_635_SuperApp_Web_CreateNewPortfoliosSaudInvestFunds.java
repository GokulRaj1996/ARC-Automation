package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_635_SuperApp_Web_CreateNewPortfoliosSaudInvestFunds extends BaseTestWeb {
    @Test
    public void createNewPortfoliosSaudInvestFunds() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_635_SuperApp_Web_CreateNewPortfoliosSaudInvestFunds",scriptname);
            landingPage.clickFundsTab();
            Thread.sleep(5000);
            landingPage.clickPortfoliosTab();
            portFoliosPage.clickInvestmentFundsFolios();
            portFoliosPage.clickNewPortFolioButton();
            createPortFoliosPage.validateSaudiIsDefaultSelected();
            createPortFoliosPage.selectInvestMentFunds();
            createPortFoliosPage.validateCreatePortfolioPopupIF();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_635_SuperApp_Web_CreateNewPortfoliosSaudInvestFunds",
                    "Error on ASW_635_SuperApp_Web_CreateNewPortfoliosSaudInvestFunds: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
