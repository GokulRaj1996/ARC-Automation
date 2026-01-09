package Tests.Android.UPM.UPMSanity;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_7628_ARB_Change_To_The_Bank_MobileNo extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "UPM-7628 ARB customer uses a mobile number that is not registered with Al Rajhi Bank, after authenticated through Nafath customer need to enter ARB registered mobile number using Android device")
    public void UPM_7628_ARB_Change_To_The_Bank_MobileNo() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_7628_ARB_Change_To_The_Bank_MobileNo";

        try {
            Report.ReportManager.CreateResultFile("Android_UPM_7628_ARB_Change_To_The_Bank_MobileNo", scriptname);
//            Report.ReportManager.clickSkip();
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(System.getProperty("ARB_Saudi_forChangeMobileNumber")).clickonConfirmBtn();
            new OtpPage(driver).EnterOTP().ValidateMobileChangeMssg("We noticed that the provided mobile number is different from the one registered in our system.")
                    .ProceedWithRegisteredMobileNo();
            new AuthenticationPage(driver).validateBackToEnterCorrectMobileNo();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Android_UPM_7628_ARB_Change_To_The_Bank_MobileNo",
                    "Error:Android_UPM_7628_ARB_Change_To_The_Bank_MobileNo /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
