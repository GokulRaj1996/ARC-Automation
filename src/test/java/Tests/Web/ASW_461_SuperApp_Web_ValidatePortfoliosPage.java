package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ASW_461_SuperApp_Web_ValidatePortfoliosPage extends BaseTestWeb {
    @Test
    public void asw461VerifyPortfoliosDashBoard() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_461_SuperApp_Web_ValidatePortfoliosPage",scriptname);

            landingPage.clickPortfoliosTab();
            portFoliosPage.validatePortFoliosPage();

            if (loginStatus) {
                System.out.println("SuccessfullyLogintoWeb");
            }else {
                System.out.println("Error on Login");
            }
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_461_SuperApp_Web_ValidatePortfoliosPage",
                    "Error on ASW_461_SuperApp_Web_ValidatePortfoliosPage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
