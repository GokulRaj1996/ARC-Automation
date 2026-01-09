package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.PasswordRecovery;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17271_Validate_forget_Pass_InValidNID_And_ValidMobileNum extends BaseTest {

    @Test(description = "Integration || Login || Validate forget password functionality with Invalid National ID/Iqama No. & Valid mobile number || IOS View || ASA-17271")
    public void Validate_forget_Pass_InValidNID_And_ValidMobileNum() throws Exception {
        try {
            ReportManager.CreateResultFile("forget_Password_with_InValidNIN_and_ValidMobileNum", this.getClass().getSimpleName());
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases().clickForgotPassword();
            new PasswordRecovery(driver)
                    .enterNationalID("2714005226").clickAnyWhere()
                    .enterMobileNum("574639760").clickAnyWhere()
                    .clickProceed()
                    .validateInvalidNiNValidMobNumErrorMssg()
                    .clickOK();
            new TopBar(driver).clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Integration || Login || Validate forget password functionality with InValid National ID/Iqama No. & Valid mobile number || IOS View || ASA-17271"
                    , "Error : Integration || Login || Validate forget password functionality with InValid National ID/Iqama No. & Valid mobile number || IOS View || ASA-17271: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}