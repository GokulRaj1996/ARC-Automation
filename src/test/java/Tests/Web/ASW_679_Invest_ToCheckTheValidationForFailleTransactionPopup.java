package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_679_Invest_ToCheckTheValidationForFailleTransactionPopup extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_679_Invest_ToCheckTheValidationForFailleTransactionPopup() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_679_Invest_ToCheckTheValidationForFailleTransactionPopup",scriptname);
            landingPage.clickFundsTab();
            tradePage.selectDividentFund();

            fundsPage.clickInvestButton();


            tradePage.selectTradeValueForInvestmentForReInvesment("100");
            BaseTest.executionStatus= "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_679_Invest_ToCheckTheValidationForFailleTransactionPopup",
                    "Error on ASW_679_Invest_ToCheckTheValidationForFailleTransactionPopup: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
