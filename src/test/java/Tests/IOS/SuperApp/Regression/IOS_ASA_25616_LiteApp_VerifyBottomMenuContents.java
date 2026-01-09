package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25616_LiteApp_VerifyBottomMenuContents extends BaseTest {
    @Test(description = "IOS_ASA_25616_LiteApp_VerifyBottomMenuContents")
    public void LiteApp_VerifyBottomMenuContents() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25616_LiteApp_VerifyBottomMenuContents", scriptName);

            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
            new Footer(driver).validateLiteAppBottomContents();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25616_LiteApp_VerifyBottomMenuContents",
                    "Error on IOS_ASA_25616_LiteApp_VerifyBottomMenuContents: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
