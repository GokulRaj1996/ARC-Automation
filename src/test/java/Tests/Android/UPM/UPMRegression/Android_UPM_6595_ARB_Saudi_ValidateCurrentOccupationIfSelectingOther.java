package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class Android_UPM_6595_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther extends BaseTest {
    @Test(description = "Android_UPM_6595_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther")
    public void UPM_6595_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6595_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther";
        try {
            ReportManager.CreateResultFile("Android_UPM_6595_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202414007", "549283685").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP().CheckTheMobileNumberAndProceed()
                    .WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_PersonalProfile_BankInfo()
                    .EnterKYC_PersonalProfile_WorkInfo("Other");
            new Common(driver).ValidateUserMovedToScr("Financial information");
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6595_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther ",
                    "Error on Android_UPM_6595_ARB_Saudi_ValidateCurrentOccupationIfSelectingOther : /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
