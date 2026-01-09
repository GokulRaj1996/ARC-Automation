package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17392_Validate_Functionality_Of_Biometric_MPIn extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Settings || To validate the functionality of Biometric and MPIN || IOS View|| ASA_17392")
    public void Validate_Functionality_Of_Biometric_MPIn() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Validate_Functionality_Of_Biometric_MPIn", this.getClass().getSimpleName());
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
            ReportManager.LogResult("micFail", "Validate_Functionality_Of_Biometric_MPIn",
                    "Error : Validate_Functionality_Of_Biometric_MPIn: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}