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
public class Android_UPM_6678_ARB_CheckNIDExpiry_E2E extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "Android_UPM_6678_ARB_CheckNIDExpiry_E2E", priority = 1)
    public void UPM_6678_ARB_CheckNIDExpiry_E2E() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_6678_ARB_CheckNIDExpiry_E2E";
        try {
            ReportManager.CreateResultFile("Android_UPM_6678_ARB_CheckNIDExpiry_E2E", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMData, "ARB_Expired_IDs");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
          new Pages.Superapp.IOS.LoginPage(driver).enterUsername(ID)
                  .enterPassword("Target@123").clickLogin().enterOTPUPM();
            new HomePage(driver).clickOnRenewID();
//            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMData, "ARB_Expired_IDs", "Status", ID);
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_6678_ARB_CheckNIDExpiry_E2E",
                    "Error on Android_UPM_6678_ARB_CheckNIDExpiry_E2E: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

