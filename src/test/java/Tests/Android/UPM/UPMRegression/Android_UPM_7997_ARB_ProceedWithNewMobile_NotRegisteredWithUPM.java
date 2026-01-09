package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class Android_UPM_7997_ARB_ProceedWithNewMobile_NotRegisteredWithUPM extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "UPM_7997_ARB_ProceedWithNewMobile_NotRegisteredWithUPM")
    public void UPM_7997_ARB_ProceedWithNewMobile_NotRegisteredWithUPM() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_7997_ARB_ProceedWithNewMobile_NotRegisteredWithUPM";
        try {
            ReportManager.CreateResultFile("Android_UPM_7997_ARB_ProceedWithNewMobile_NotRegisteredWithUPM", scriptname);
//            Report.ReportManager.clickSkip();
//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMData, "IDsNotRegisteredWithUPM");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////

            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).VerifyThatTheUserIsOnTheWelcomeScr().clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(ID).clickonConfirmBtn();
            new OtpPage(driver).EnterOTP().ValidateMobileChangeMssg("We have identified that you have different mobile no. in Alrajhi bank")
                    .ProceedWithNewMobileNo().ValidateUserProceedToNafathScr();
            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMData, "IDsNotRegisteredWithUPM", "Status", ID);

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_7997_ARB_ProceedWithNewMobile_NotRegisteredWithUPM",
                    "Error: Android_UPM_7997_ARB_ProceedWithNewMobile_NotRegisteredWithUPM /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
