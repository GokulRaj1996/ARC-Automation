package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class IOS_UPM_7631_ARB_Change_To_The_Bank_MobileNo extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "IOS_UPM_7631_ARB_Change_To_The_Bank_MobileNo")
    public void IOS_UPM_7631_ARB_Change_To_The_Bank_MobileNo() {
        String scriptname = "IOS_UPM_7631_ARB_Change_To_The_Bank_MobileNo";

        try {
            ReportManager.CreateResultFile("IOS_UPM_7631_ARB_Change_To_The_Bank_MobileNo", scriptname);
//            Report.ReportManager.clickSkip();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(System.getProperty("ARB_Saudi_forChangeMobileNumber")).clickonConfirmBtn();
            new OtpPage(driver).EnterOTP().ProceedWithRegisteredMobileNo();
            new AuthenticationPage(driver).validateBackToEnterCorrectMobileNo();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_7631_ARB_Change_To_The_Bank_MobileNo",
                    "Error: IOS_UPM_7631_ARB_Change_To_The_Bank_MobileNo /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
