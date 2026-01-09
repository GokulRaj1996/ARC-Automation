package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.FamilyMembersPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class IOS_UPM_ARCD_19929_NonARB_CheckMinorOnBoarding extends BaseTest {

    @Test(description = "IOS_UPM_ARCD_19929_NonARB_CheckMinorOnBoarding", priority = 1)
    public void UPM_ARCD_19929_NonARB_CheckMinorOnBoarding() {
        upmProduct_flag = true;
        String scriptName = "IOS_UPM_ARCD_19929_NonARB_CheckMinorOnBoarding";
        try {
            ReportManager.CreateResultFile("IOS_UPM_ARCD_19929_NonARB_CheckMinorOnBoarding", scriptName);
            // username"autot046"
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnFamilyMembers();
            new FamilyMembersPage(driver).clickOnOnboardingMinorNonARB()
                    .validateErrorMssgNonARBMinor();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            //BackToHome
//            new TopBar(driver).clickOnBackBtn();
//            new Footer(driver).clickOnHome();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_ARCD_19929_NonARB_CheckMinorOnBoarding",
                    "Error on IOS_UPM_ARCD_19929_NonARB_CheckMinorOnBoarding: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

