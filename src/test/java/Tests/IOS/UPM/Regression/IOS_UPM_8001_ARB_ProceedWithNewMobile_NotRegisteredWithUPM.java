package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;
public class IOS_UPM_8001_ARB_ProceedWithNewMobile_NotRegisteredWithUPM extends BaseTest {
    ReportManager ReportManager;
    @Test(description = "IOS_UPM_8001_ARB_ProceedWithNewMobile_NotRegisteredWithUPM")
    public void UPM_8001_ARB_ProceedWithNewMobile_NotRegisteredWithUPM() {
        String scriptName = "IOS_UPM_8001_ARB_ProceedWithNewMobile_NotRegisteredWithUPM";
        upmProduct_flag = true;
        try {
            Report.ReportManager.CreateResultFile("IOS_UPM_8001_ARB_ProceedWithNewMobile_NotRegisteredWithUPM", scriptName);
//            Report.ReportManager.clickSkip();
//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMDataIOS, "IDsNotRegisteredWithUPM");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndRandomMobileNumber(ID).clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .ValidateMobileChangeMssg("We noticed that the provided mobile number is different from the one registered in our system.")
                    .ProceedWithNewMobileNo()
                    .ValidateMobileChangeMssg("Number Updated")
                    .clickOnOkBtn()
                    .ValidateUserProceedToNafathScr();
            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMDataIOS, "IDsNotRegisteredWithUPM", "Status", ID_UPM);

            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "IOS_UPM_8001_ARB_ProceedWithNewMobile_NotRegisteredWithUPM",
                    "Error: IOS_UPM_8001_ARB_ProceedWithNewMobile_NotRegisteredWithUPM /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
