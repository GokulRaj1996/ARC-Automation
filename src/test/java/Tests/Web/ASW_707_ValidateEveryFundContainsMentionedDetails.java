package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_707_ValidateEveryFundContainsMentionedDetails extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_707_ValidateEveryFundContainsMentionedDetails() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_707_ValidateEveryFundContainsMentionedDetails",scriptname);
            landingPage.clickFundsTab();


            fundsPage.verifyInvestmentFundDetailsOnFundsPage();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_707_ValidateEveryFundContainsMentionedDetails",
                    "Error on ASW_707_ValidateEveryFundContainsMentionedDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
