package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class IOS_UPM_7630_ARB_Continue_with_MobileNo_NotRegistered extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "IOS_UPM_7630_ARB_Continue_with_MobileNo_NotRegistered")
    public void IOS_UPM_7630_ARB_Continue_with_MobileNo_NotRegistered() {
        String scriptname = "IOS_UPM_7630_ARB_Continue_with_MobileNo_NotRegistered";
        upmProduct_flag = true;
        try {
            ReportManager.CreateResultFile("IOS_UPM_7630_ARB_Continue_with_MobileNo_NotRegistered", scriptname);
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(System.getProperty("ARB_Saudi_forChangeMobileNumber")).clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .ProceedWithNewMobileNo()
                    .WaitToPassNafathPage()
                    .verifyUpdateMobileNumber();
            new NafathPage(driver).validateOnNafathButton();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_7630_ARB_Continue_with_MobileNo_NotRegistered",
                    "Error: IOS_UPM_7630_ARB_Continue_with_MobileNo_NotRegistered /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
