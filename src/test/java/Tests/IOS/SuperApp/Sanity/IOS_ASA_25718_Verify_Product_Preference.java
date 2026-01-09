package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.PasswordPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25718_Verify_Product_Preference extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_25718_Verify_Product_Preference")
    public void verifyCreateAlert() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_25718_Verify_Product_Preference", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnPassword();
//            new PasswordPage(driver).enterOldPassword("Qwe123")
//                    .enterNewPassword("Asd123")
//                    .enterConfirmPassword("Asd123")
//                    .clickOnSaveButton()
//                    .clickOnConfirmButton()
//                    .validateOnSuccessScreen();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_25718_Verify_Product_Preference",
                    "Error on IOS_ASA_25718_Verify_Product_Preference: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
