package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_7996_ARB_Saudi_ValidateAddAnotherNationalityUSA extends BaseTest {

    @Test(description = "Android_UPM_7996_ARB_Saudi_ValidateAddAnotherNationalityUSA ")
    public void UPM_7996_ARB_Saudi_ValidateAddAnotherNationalityUSA() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_7996_ARB_Saudi_ValidateAddAnotherNationalityUSA";
        try {
            ReportManager.CreateResultFile("Android_UPM_7996_ARB_Saudi_ValidateAddAnotherNationalityUSA", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202413991", "549283685").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi()
//                    .EnterKYC_PersonalProfile_AnotherNationality()
                    .validateUSANationality();
            BaseTest.executionStatus = "Success";
            ////////////////////////////////////////////////////////

            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_7996_ARB_Saudi_ValidateAddAnotherNationalityUSA ",
                    "Error on Android_UPM_7996_ARB_Saudi_ValidateAddAnotherNationalityUSA : /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
