package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_753_SuperApp_Web_IF_ReInvestmentDividend extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_753_SuperApp_Web_IF_ReInvestmentDividend() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_753_SuperApp_Web_IF_ReInvestmentDividend",scriptname);
            landingPage.clickFundsTab();
            tradePage.selectDividentFund();

            fundsPage.clickInvestButton();


            tradePage.selectTradeValueForInvestmentForReInvesment("100");
            BaseTest.executionStatus= "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_753_SuperApp_Web_IF_ReInvestmentDividend",
                    "Error on ASW_753_SuperApp_Web_IF_ReInvestmentDividend: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
