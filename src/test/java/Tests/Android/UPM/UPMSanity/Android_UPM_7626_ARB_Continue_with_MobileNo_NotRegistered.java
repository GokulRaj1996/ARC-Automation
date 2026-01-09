package Tests.Android.UPM.UPMSanity;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_7626_ARB_Continue_with_MobileNo_NotRegistered extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "UPM-7626 ARB customer uses a mobile number that is not registered with Al Rajhi Bank, the customer will be authenticated through Nafath using Android device")
    public void UPM_7626_ARB_Continue_with_MobileNo_NotRegistered() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_7626_ARB_Continue_with_MobileNo_NotRegistered";
        try {
            ReportManager.CreateResultFile("Android_UPM_7626_ARB_Continue_with_MobileNo_NotRegistered", scriptname);
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(System.getProperty("ARB_Saudi_forChangeMobileNumber")).clickonConfirmBtn();
            new OtpPage(driver).EnterOTP().ValidateMobileChangeMssg("We noticed that the provided mobile number is different from the one registered in our system.")
                    .ProceedWithNewMobileNo().ValidateUserProceedToNafathScr();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_7626_ARB_Continue_with_MobileNo_NotRegistered",
                    "Error: Android_UPM_7626_ARB_Continue_with_MobileNo_NotRegistered /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
