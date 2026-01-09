package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.LoginPage;
import Pages.Superapp.IOS.PasswordRecovery;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17273_Validate_UserName_InValidNID_And_InValidMobileNum extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Integration || Login || Validate forget user name functionality with Invalid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17273")
    public void Validate_UserName_InValidNID_And_InValidMobileNum() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("forget_UserName_with_InValidNID_and_InValidMobileNum", this.getClass().getSimpleName());
            new LoginPage(driver).allowAlert().switchToSITLoginCases().switchToEnglishLoginCases().clickForgotUsername();
            new PasswordRecovery(driver)
                    .enterNationalID("1200011755").clickAnyWhere()
                    .enterMobileNum("574009760").clickAnyWhere()
                    .clickProceed()
                    .validateInvalidNinErrorMssg()
                    .clickOK();
            new TopBar(driver).clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Integration || Login || Validate forget user name functionality with Invalid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17273"
                    , "Error : Integration || Login || Validate forget user name functionality with Invalid National ID/Iqama No. & invalid mobile number || IOS View || ASA-17273: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}