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

public class Android_UPM_ARCD_19936_NonARB_CheckMinorOnBoarding extends BaseTest {

    @Test(description = "Android_UPM_ARCD_19936_NonARB_CheckMinorOnBoarding", priority = 1)
    public void UPM_ARCD_19936_NonARB_CheckMinorOnBoarding() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_ARCD_19936_NonARB_CheckMinorOnBoarding";
        try {
            ReportManager.CreateResultFile("Android_UPM_ARCD_19936_NonARB_CheckMinorOnBoarding", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            new HomePage(driver).clickOnDiscoverTab();
            new DiscoverPage(driver) .clickOnExtrasTab()
                    .clickOnFamilyMembers();
            new FamilyMembersPage(driver).clickOnOnboardingMinorNonARB()
                    .validateErrorMssgNonARBMinor();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            //BackToHome
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_ARCD_19936_NonARB_CheckMinorOnBoarding",
                    "Error on Android_UPM_ARCD_19936_NonARB_CheckMinorOnBoarding: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

