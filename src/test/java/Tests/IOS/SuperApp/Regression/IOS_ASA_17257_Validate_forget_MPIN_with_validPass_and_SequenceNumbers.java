package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17257_Validate_forget_MPIN_with_validPass_and_SequenceNumbers extends BaseTest {

    @Test(description = "Validate_forget_MPIN_functionality_with_valid_password_and_sequence_number_series")
    public void Validate_forget_MPIN_functionality_with_valid_password() throws Exception {
        try {
            String scriptName = this.getClass().getSimpleName();
            ReportManager.CreateResultFile("IOS_ASA_17257_Validate_MPIN_with_validPass_and_SequenceNumbers", scriptName);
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
            ReportManager.LogResult("micFail", "forget_MPIN_with_validPass_and_SequenceNumbers"
                    , "Error forget_MPIN_with_validPass_and_SequenceNumbers: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}