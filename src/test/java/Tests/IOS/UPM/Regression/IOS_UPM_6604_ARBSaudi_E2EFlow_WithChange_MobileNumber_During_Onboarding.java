package Tests.IOS.UPM.Regression;

import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;
import static Random.Random.GeneratingRandomStringBounded;

public class IOS_UPM_6604_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding extends BaseTest {

    @Test(description = "IOS_UPM_6604_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding", priority = 1)
    public void UPM_6604_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding() {
        upmProduct_flag = true;
        String scriptname = "IOS_UPM_6604_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding";
        try {
            ReportManager.CreateResultFile("IOS_UPM_6604_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            String RandomMobile = GeneratingRandomStringBounded(5);
            String FullMobileNum = "5746" + RandomMobile;
            new LoginPage(driver).clickOpenAccountBtn();
            new WelcomePage(driver).clickOnLetsStartBtn();
            new SkippedAndBeginPage(driver).clickOnSkipBtn().clickOnProceedBtn();
            new AuthenticationPage(driver).EnterNidAndMobileNumberNoReadingFromFile("1202448146",FullMobileNum)
                    .clickonConfirmBtn();
            new OtpPage(driver).EnterOTP()
                    .ProceedWithNewMobileNo()
                    .verifyUpdateMobileNumber()
                    .WaitToPassNafathPage();
            BaseTest.executionStatus = "Success";
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_6604_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding",
                    "Error on IOS_UPM_6604_ARBSaudi_E2EFlow_WithChange_MobileNumber_During_Onboarding: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

    }

