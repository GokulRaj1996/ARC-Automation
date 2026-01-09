package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_8000_NonARB_NonSaudi_ValidateAddAnotherNationalityUSA extends BaseTest {

    @Test(description = "Android_UPM_8000_NonARB_NonSaudi_ValidateAddAnotherNationalityUSA")
    public void UPM_8000_NonARB_NonSaudi_ValidateAddAnotherNationalityUSA() {
        upmProduct_flag = true;
        String scriptname ="Android_UPM_8000_NonARB_NonSaudi_ValidateAddAnotherNationalityUSA";
        try {
            ReportManager.CreateResultFile("Android_UPM_8000_NonARB_NonSaudi_ValidateAddAnotherNationalityUSA", scriptname);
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
//                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .validateUSANationality();
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////
            // Update the Excel
//            StoreValue(FullPathUPMData, "NonARB_NonSaudi", "Status", ID);
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_8000_NonARB_NonSaudi_ValidateAddAnotherNationalityUSA",
                    "Error on Android_UPM_8000_NonARB_NonSaudi_ValidateAddAnotherNationalityUSA : /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
