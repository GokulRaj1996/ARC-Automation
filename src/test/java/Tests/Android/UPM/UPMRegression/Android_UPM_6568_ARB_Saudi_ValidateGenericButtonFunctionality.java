package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality extends BaseTest {

    @Test(description = "Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality")
    public void UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality";
        try {
            ReportManager.CreateResultFile("Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202413983", "549283685").clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .WaitToPassNafathPage();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).EnterKYC_PersonalProfile_PersonalInformation()
                    .EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi();
            new Common(driver).clicOnBack().clicOnBack().ValidateUserMovedToScr("Personal Profile");
            new KYCPage(driver).clickOnProceed_PersonalInformation();
            new Common(driver).validateUserProceedToMailingDetails()
                    .clicOnXMark().clicOnYesExitBtn().ValidateUserMovedToAuthenticationScr("Open a Customer Account");
            BaseTest.executionStatus = "Success";

            ////////////////////////////////////////////////////////
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality",
                    "Error on Android_UPM_6568_ARB_Saudi_ValidateGenericButtonFunctionality: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
