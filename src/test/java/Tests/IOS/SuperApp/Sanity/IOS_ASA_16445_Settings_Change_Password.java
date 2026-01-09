package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.PasswordPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16445_Settings_Change_Password extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Superapp || Password || To validate Password functionality -IOS || ASA-16445")
    public void verifyCreateAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Superapp || Password || To validate Password functionality -IOS || ASA-16445", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnPassword();
            new PasswordPage(driver).enterOldPassword("Qwe123")
                    .enterNewPassword("Asd123")
                    .enterConfirmPassword("Asd123")
                    .clickOnSaveButton()
                    .clickOnConfirmButton()
                    .validateOnSuccessScreen();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Superapp || Password || To validate Password functionality -IOS || ASA-16445",
                    "Error on Verify Superapp || Password || To validate Password functionality -IOS || ASA-16445: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
