package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class IOS_UPM_6680_NonARB_CheckNIDExpiry_E2E extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "IOS_UPM_6680_NonARB_CheckNIDExpiry_E2E", priority = 1)
    public void UPM_6680_NonARB_CheckNIDExpiry_E2E() {
        upmProduct_flag = true;
        String scriptname = "IOS_UPM_6680_NonARB_CheckNIDExpiry_E2E";
        try {
            ReportManager.CreateResultFile("IOS_UPM_6680_NonARB_CheckNIDExpiry_E2E", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMDataIOS, "NonARB_Expired_IDs");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////
          new Pages.Superapp.IOS.LoginPage(driver).enterUsername(ID)
                  .enterPassword("Target@123").clickLoginUpm();
            new HomePage(driver).clickOnRenewID();
            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMDataIOS, "NonARB_Expired_IDs", "Status", ID);
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6680_NonARB_CheckNIDExpiry_E2E",
                    "Error on IOS_UPM_6680_NonARB_CheckNIDExpiry_E2E: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

