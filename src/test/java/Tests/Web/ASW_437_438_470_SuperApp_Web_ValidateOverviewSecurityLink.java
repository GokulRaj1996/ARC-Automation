package Tests.Web;

import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_437_438_470_SuperApp_Web_ValidateOverviewSecurityLink extends BaseTestWeb {
    ReportManager reportManager;
    @Test(priority = 1)
    public void validateOverviewSecurityLink() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ASW_437_438_470_SuperApp_Web_ValidateOverviewSecurityLink";
        try {
            ReportManager.CreateResultFile("validateOverviewSecurityLink",scriptname);
            loginPage.switchToSIT();
            loginPage.clickOnlineSecurityOverview();
            loginPage.verifyOnlineSecurityPopUpAndDownload("International-Brokerage-Privacy.pdf");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validateOverviewSecurityLink",
                    "Error on validateOverviewSecurityLink: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
