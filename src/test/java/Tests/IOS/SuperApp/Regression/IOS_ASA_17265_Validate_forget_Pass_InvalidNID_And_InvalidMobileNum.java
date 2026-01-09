package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.PasswordRecovery;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17265_Validate_forget_Pass_InvalidNID_And_InvalidMobileNum extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Integration || Login || Validate forget password functionality with invalid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17265")
    public void Validate_forget_Pass_InvalidNID_And_InvalidMobileNum() throws Exception {
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("forget_Password_with_invalid_NINandMobileNum", this.getClass().getSimpleName());
            new LoginPage(driver)
                    .allowAlert()
                    .switchToSITLoginCases()
                    .switchToEnglishLoginCases()
                    .clickForgotPassword();
                   // .hideMarketStatus();
            new PasswordRecovery(driver)
                    .enterNationalID("2714005226").clickAnyWhere()
                    .enterMobileNum("549200685").clickAnyWhere()
                    .clickProceed()
                    .validateErrorMssg()
                    .clickOK();
            new TopBar(driver).clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Integration || Login || Validate forget password functionality with invalid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17265"
                    , "Error : Integration || Login || Validate forget password functionality with invalid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17265: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}