package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.PasswordRecovery;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17270_Validate_forget_Pass_ValidNID_And_InvalidMobileNum extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Integration || Login || Validate forget password functionality with valid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17270")
    public void Validate_forget_Pass_ValidNID_And_InvalidMobileNum() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("forget_Password_with_ValidNIN_and_InvalidMobileNum", this.getClass().getSimpleName());
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases().clickForgotPassword();
            new PasswordRecovery(driver)
                    .enterNationalID("1202411755").clickAnyWhere()
                    .enterMobileNum("549200685").clickAnyWhere()
                    .clickProceed()
                    .validateIncorrectMobileErrorMssg()
                    .clickOK();
            new TopBar(driver).clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Integration || Login || Validate forget password functionality with Valid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17270"
                    , "Error : Integration || Login || Validate forget password functionality with Valid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17270: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}