package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class ASW_425_430_469_SuperApp_Web_ValidatePrivacyPolicy extends BaseTestWeb {
    ReportManager reportManager;
    @Test(priority = 1)
    public void validatePrivacyPolicy() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ASW_425_430_469_SuperApp_Web_ValidatePrivacyPolicy";
        try {
            ReportManager.CreateResultFile("validatePrivacyPolicy",scriptname);
            try {
                landingPage.clickUserAvatar();
                Thread.sleep(2000);
                landingPage.clickLogout();
                Thread.sleep(3000);
            } catch (Exception e) {
                driver.browser().deleteAllCookies();
                driver.browser().navigateToURL(baseURL);
                Thread.sleep(5000);
            }
            if (driver.element().isElementDisplayed(By.id("username-input"))) {
                loginPage.clickPrivacyPolicy();
                loginPage.verifyPrivacyPolicyPopUpAndDownload("International-Brokerage-Privacy.pdf");
            } else {
                ReportManager.LogResult("micFail", "Not on login page",
                        "Could not find username field after logout/navigation.");
            }

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validatePrivacyPolicy",
                    "Error on validatePrivacyPolicy: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    
}
