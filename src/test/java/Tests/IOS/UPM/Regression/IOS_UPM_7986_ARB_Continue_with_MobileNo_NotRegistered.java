package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class IOS_UPM_7986_ARB_Continue_with_MobileNo_NotRegistered extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "IOS_UPM_7986_ARB_Continue_with_MobileNo_NotRegistered")
    public void IOS_UPM_7986_ARB_Continue_withMobileNo_NotRegistered() {
        String scriptname = "IOS_UPM_7986_ARB_Continue_with_MobileNo_NotRegistered";
        upmProduct_flag = true;
        try {
            Report.ReportManager.CreateResultFile("IOS_UPM_7986_ARB_Continue_with_MobileNo_NotRegistered", scriptname);
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(System.getProperty("ARB_Saudi_forChangeMobileNumber"))
                    .clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .ValidateMobileChangeMssg("We noticed that the provided mobile number is different from the one registered in our system.")
                    .ProceedWithNewMobileNo()
                    .verifyUpdateMobileNumber()
                    .ValidateUserProceedToNafathScr();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "IOS_UPM_7986_ARB_Continue_with_MobileNo_NotRegistered",
                    "Error: IOS_UPM_7986_ARB_Continue_with_MobileNo_NotRegistered /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
