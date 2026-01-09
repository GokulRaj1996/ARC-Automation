package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_459_ASW_553_SuperApp_Web_ValidatePortfoliosPage extends BaseTestWeb {
    @Test(priority = 1)
    public void asw459VerifyPortfoliosActionForSaudi() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_459_ASW_553_SuperApp_Web_ValidatePortfoliosPage",scriptname);

            landingPage.clickPortfoliosTab();
            portFoliosPage.clickSaudiPortFolios();
            portFoliosPage.clickSaudiPortFoliosThreeDot();
            portFoliosPage.validatePortFoliosActionsMenu();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_459_ASW_553_SuperApp_Web_ValidatePortfoliosPage",
                    "Error on ASW_459_ASW_553_SuperApp_Web_ValidatePortfoliosPage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
