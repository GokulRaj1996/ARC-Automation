package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_446_SuperApp_Web_ValidatePortfoliosPage extends BaseTestWeb {
    ReportManager ReportManager;

    @Test
    public void asw459VerifyPortfoliosActionForSaudi() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_446_SuperApp_Web_Validate_PortfoliosPage",scriptname);
            ReportManager = new ReportManager(driver);
            landingPage.clickPortfoliosTab();
            portFoliosPage.clickSaudiPortFolios();
            portFoliosPage.clickSaudiPortFoliosThreeDot();
            portFoliosPage.validatePortFoliosActionsMenu();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_446_SuperApp_Web_ValidatePortfoliosPage",
                    "Error on ASW_446_SuperApp_Web_ValidatePortfoliosPage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
