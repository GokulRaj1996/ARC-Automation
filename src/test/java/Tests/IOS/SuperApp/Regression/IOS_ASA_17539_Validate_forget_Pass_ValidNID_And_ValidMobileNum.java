package Tests.IOS.SuperApp.Regression;

import Helper.OtpReader;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17539_Validate_forget_Pass_ValidNID_And_ValidMobileNum extends BaseTest {

    @Test(description = "Login || Forgot Password update in || Check & validate of forgot password page filed with valid data || IOS View || ASA-17539")
    public void Validate_forget_Pass_ValidNID_And_ValidMobileNum() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17539_Validate_forget_Pass_ValidNID_And_ValidMobileNum", this.getClass().getSimpleName());
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases().hideMarketStatus().clickForgotPassword();
            new PasswordRecovery(driver).enterNationalID("2912459027").clickAnyWhere()
                    .enterMobileNum("574639760").clickAnyWhere()
                    .clickProceed();
            new CashTransfersPage(driver).enterOtp();
            new PasswordPage(driver).enterNewPassword_Login()
                    .enterConfirmPassword_Login()
                    .ValidateEnabledSubmitBTN()
                    .clickOnSubmitBTN().validateOnSuccessScreen().validateSuccessForgetPass();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17539_Validate_forget_Pass_ValidNID_And_ValidMobileNum", "Error : IOS_ASA_17539_Validate_forget_Pass_ValidNID_And_ValidMobileNum: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}