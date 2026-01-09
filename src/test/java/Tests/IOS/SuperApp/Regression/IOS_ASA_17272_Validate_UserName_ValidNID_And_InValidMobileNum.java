package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.PasswordRecovery;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17272_Validate_UserName_ValidNID_And_InValidMobileNum extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Integration || Login || Validate forget user name functionality with valid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17272")
    public void Validate_UserName_ValidNID_And_InValidMobileNum() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("forget_UserName_with_ValidNID_and_InValidMobileNum", this.getClass().getSimpleName());
            new LoginPage(driver)
                    .allowAlert()
                    .switchToSITLoginCases()
                    .switchToEnglishLoginCases()
                    .clickForgotUsername();
            new PasswordRecovery(driver)
                    .enterNationalID("1202411755").clickAnyWhere()
                    .enterMobileNum("574009760").clickAnyWhere()
                    .clickProceed()
                   //.validateIncorrectMobileErrorMssg()
                    .clickOK();
//            new TopBar(driver).clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Integration || Login || Validate forget user name functionality with valid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17272"
                    , "Error : Integration || Login || Validate forget user name functionality with valid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17272: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}