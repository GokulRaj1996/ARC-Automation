package Tests.Android.UPM.UPMRegression;

import Pages.Superapp.IOS.TopBar;
import Pages.UPM.Android.Common;
import Pages.UPM.Android.HomePage;
import Pages.UPM.Android.KYCPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;
public class Android_UPM_6608_ARB_CheckUpdateKYCOption extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "UPM_6608_ARB_CheckUpdateKYCOption", priority = 1)
    public void UPM_6608_ARB_CheckUpdateKYCOption() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6608_ARB_CheckUpdateKYCOption";
        try {
            ReportManager.CreateResultFile("Android_UPM_6608_ARB_CheckUpdateKYCOption", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMData, "ARB_Expired_KYC");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
          new Pages.Superapp.IOS.LoginPage(driver).enterUsername(ID)
                  .enterPassword("Aa123123").clickLogin().enterOTPUPM();
            new HomePage(driver).clickOnUpdateKYC();
            new Common(driver).clickOnOKSomethingWrong();
            new KYCPage(driver).ValidateUserForwardToUpdateKYC();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
//           new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6608_ARB_CheckUpdateKYCOption",
                    "Error on Android_UPM_6608_ARB_CheckUpdateKYCOption: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

