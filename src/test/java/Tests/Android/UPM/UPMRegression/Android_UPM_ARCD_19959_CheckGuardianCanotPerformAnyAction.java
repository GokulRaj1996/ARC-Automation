package Tests.Android.UPM.UPMRegression;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Pages.UPM.Android.DiscoverPage;
import Pages.UPM.Android.FamilyMembersPage;
import Pages.UPM.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.GetID;
import static Helper.ExcelReader.freaddata_diff;

public class Android_UPM_ARCD_19959_CheckGuardianCanotPerformAnyAction extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "Android_UPM_ARCD_19959_CheckGuardianCanotPerformAnyAction", priority = 1)
    public void UPM_ARCD_19959_CheckGuardianCanotPerformAnyAction() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_ARCD_19959_CheckGuardianCanotPerformAnyAction";
        try {
            ReportManager.CreateResultFile("Android_UPM_ARCD_19959_CheckGuardianCanotPerformAnyAction", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
//            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
//            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("family127")
//                    .enterPassword("Aa123123").clickLogin().enterOTPUPM();
            new HomePage(driver).clickOnDiscoverTab();
            new DiscoverPage(driver).clickOnExtrasTab().clickOnFamilyMembers();
            new FamilyMembersPage(driver).clickOnViewHolding()
                    .clickOnSwitchToMainBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_ARCD_19959_CheckGuardianCanotPerformAnyAction",
                    "Error on Android_UPM_ARCD_19959_CheckGuardianCanotPerformAnyAction: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

