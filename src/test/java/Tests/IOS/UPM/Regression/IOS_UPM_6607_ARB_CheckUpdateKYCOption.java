package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.TopBar;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Helper.ExcelReader.GetID;
import static Helper.ExcelReader.freaddata_diff;

public class IOS_UPM_6607_ARB_CheckUpdateKYCOption extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "IOS_UPM_6607_ARB_CheckUpdateKYCOption", priority = 1)
    public void UPM_6607_ARB_CheckUpdateKYCOption() {
        upmProduct_flag = true;
        String scriptname = "IOS_UPM_6607_ARB_CheckUpdateKYCOption";
        try {
            ReportManager.CreateResultFile("IOS_UPM_6607_ARB_CheckUpdateKYCOption", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMDataIOS, "ARB_Expired_KYC");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            System.out.println("The ID is  " + ID);
//////////////////////////////////////////////////////////////////////////////////////////
          new Pages.Superapp.IOS.LoginPage(driver).enterUsername(ID)
                  .enterPassword("Target@123").clickLogin();
            new HomePage(driver).clickOnUpdateKYC();
//            new Common(driver).clickOnOKSomethingWrong();
            // check the below method for ios >>>>> TODO
//            new KYCPage(driver).ValidateUserForwardTo();
            new Common(driver).ValidateUserMovedToScr("Personal information");
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6607_ARB_CheckUpdateKYCOption",
                    "Error on IOS_UPM_6607_ARB_CheckUpdateKYCOption: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

