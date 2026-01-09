package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import io.grpc.internal.JsonUtil;
import org.testng.annotations.Test;

import static Pages.Superapp.IOS.PasswordPage.getStoredPassword;
import static Pages.Superapp.IOS.PasswordPage.storePassword;

public class IOS_ASA_17427_Validate_Password_Functionality extends BaseTest {
    ReportManager ReportManager;


    @Test(description = "Superapp || Password || To validate Password functionality -IOS || ASA-17427")
    public void Validate_Password_Functionality() throws Exception {
        String oldPassword = getStoredPassword();
        System.out.println("The Old Password is "+ oldPassword);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Validate_Password_Functionality", this.getClass().getSimpleName());
            new LoginPage(driver)
                    .allowAlert()
                    .switchToEnglishLoginCases()
                    .switchToSITLoginCases()
                    .enterUsername("testauto388")
                    .enterPassword(oldPassword,"Y")
                    .clickLogin()
                    .enterOtp();
            ReportManager.clickSkip();
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnPassword();
            new PasswordPage(driver).enterOldPassword(oldPassword);
            String NewPassword = "Target@" + RandomStrings.GeneratingRandomNumbers(5);
//            storePassword(NewPassword);
//            String storedPassword = getStoredPassword();
            System.out.println("The new password is : " + NewPassword);
            new PasswordPage(driver).enterNewPassword(NewPassword)
                    .enterConfirmPassword(NewPassword)
                    .clickOnSaveButton().clickOnSaveButton()
                    .clickOnConfirmButton()
                    .clickOnDoneButton();
            storePassword(NewPassword);
            String storedPassword = getStoredPassword();
            System.out.println("The new stored password is : " + storedPassword);
            new LoginPage(driver).enterUsername("testauto388")
                    .enterPassword("","Y")
                    .clickLogin();
                    //.enterOtp();
           // reportManager.clickSkip();
           // new HomePage(driver).validateOnHomeScrExist();
//                    .logout();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate_Password_Functionality",
                    "Error on Validate_Password_Functionality: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}