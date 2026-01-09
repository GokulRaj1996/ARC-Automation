package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17527_Settings_VerifyUsabilityOfDifferentThemes extends BaseTest {

    @Test(description = "IOS_ASA_17527_Settings_VerifyUsabilityOfDifferentThemes")
    public void VerifyUsabilityOfDifferentThemes() throws InterruptedException {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17527_Settings_VerifyUsabilityOfDifferentThemes", scriptName);
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnTheme()
                    //.VerifyThemesOptions()
                    .ThemesOptions();
            BaseTest.executionStatus = "Success";
            // BackToHom
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17527_Settings_VerifyUsabilityOfDifferentThemes",
                    "Error on IOS_ASA_17527_Settings_VerifyUsabilityOfDifferentThemes: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
