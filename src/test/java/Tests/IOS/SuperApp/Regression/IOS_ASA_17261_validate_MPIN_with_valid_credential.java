package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17261_validate_MPIN_with_valid_credential extends BaseTest {


    @Test(description="Integration | Login || Validate forget MPIN functionality with Valid password ")
    public void Validate_forget_MPIN_functionality_with_Valid_password() {

        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17261_validate_MPIN_with_valid_credential", scriptName);
            new HomePage(driver).ClickOnAvatarEN();
            ReportManager.clickGotit();
            new Profile_SettingsPage(driver).clickOnMPin().enableMPinToggle();
            new LoginPage(driver).TypeMPIN();
            new Profile_SettingsPage(driver).clickDone().disableMPinToggle()
                    .enableBiometricToggle();
            new LoginPage(driver).passActivateBiometrics();
            new Profile_SettingsPage(driver).disableBiometricToggle();
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validate_MPIN_with_valid_credential",
                    "Error on validate_MPIN_with_valid_credential: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
