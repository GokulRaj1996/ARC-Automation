package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17255_Validate_forget_MPIN_functionality_with_invalid_password extends BaseTest {

    @Test(description = "Validate_forget_MPIN_functionality_with_invalid_password_IOS_View_ASA-17255")
    public void Validate_forget_MPIN_functionality_with_invalid_password() throws Exception {

        try {
            String scriptName = this.getClass().getSimpleName();
            ReportManager.CreateResultFile("IOS_ASA_17255_Validate_forget_MPIN_functionality_with_invalid_password", scriptName);
           /* new LoginPage(driver)
                    .switchToEnglish()
                    .switchToSIT()
                    .enterUsername("testauto388")
                    .enterPassword("Target@123")
                    .clickActivateMPIN()
                    .enterOtp()
                    .TypeMPIN("24680")
                    .TypeMPIN("24680")
                    .clickNoBiometric();
            ReportManager.clickGotit();*/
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
            ReportManager.LogResult("micFail", "Integration | Login || Validate forget MPIN functionality with invalid password || IOS View || ASA-17255"
                    , "Error : Integration | Login || Validate forget MPIN functionality with invalid password || IOS View || ASA-17255: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}