package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class Android_UPM_6598_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther extends BaseTest {


    @Test(description = "UPM_6598_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther")
    public void UPM_6598_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther() {
        upmProduct_flag = true;
        try {
            String scriptname = "Android_UPM_6598_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther";
            ReportManager.CreateResultFile("Android_UPM_6598_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("2470095379", "574639760").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformationNonSaudi()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
                    .EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi("125555555")
                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .EnterKYC_BankAccountInfoNonArb()
                    .EnterKYC_PersonalProfile_WorkInfo("Other");
            new Common(driver).ValidateUserMovedToScr("Financial information");
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6598_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther ",
                    "Error on Android_UPM_6598_NonARB_NonSaudi_ValidateCurrentOccupationIfSelectingOther : /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
