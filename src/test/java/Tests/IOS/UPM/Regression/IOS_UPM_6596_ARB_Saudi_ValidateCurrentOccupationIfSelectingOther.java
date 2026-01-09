package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class IOS_UPM_6596_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther extends BaseTest {
    @Test(description = "IOS_UPM_6596_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther")
    public void IOS_UPM_6596_ARB_Saudi_ValidateCurrentOccupation_IfSelectingOther() {
        String scriptname = "IOS_UPM_6596_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_6596_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202788566", "574639760").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP();
//                    .CheckTheMobileNumberAndProceed();;
//                    .WaitToPassNafathPage();
//            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_PersonalProfile_BankInfo()
                    .EnterKYC_PersonalProfile_WorkInfo("Other");
            new Common(driver).ValidateUserMovedToScr("Income Details");
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6596_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther ",
                    "Error on IOS_UPM_6596_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther : /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
