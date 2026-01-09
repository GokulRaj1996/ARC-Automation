package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.FamilyMembersPage;
import Pages.Superapp.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class IOS_UPM_ARCD_19987_CheckGuardianCannotPerformAnyAction extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "IOS_UPM_ARCD_19987_CheckGuardianCannotPerformAnyAction", priority = 1)
    public void ARCD_19959_CheckGuardianCanNotPerformAnyAction() {
        upmProduct_flag = true;
        String scriptname = "IOS_UPM_ARCD_19987_CheckGuardianCannotPerformAnyAction";
        try {
            ReportManager.CreateResultFile("IOS_UPM_ARCD_19987_CheckGuardianCannotPerformAnyAction", scriptname);
//////////////////////////////////////////////////////////////////////////////////////////
//            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
//            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("family127")
//                    .enterPassword("Aa123123").clickLogin().enterOTPUPM();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnFamilyMembers();
            new FamilyMembersPage(driver).clickOnViewHolding()
                    .clickOnSwitchToMainBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            //BackToHome
//            new TopBar(driver).clickOnBackBtn().clickOnBackBtn().clickOnBackBtn();
//            new Footer(driver).clickOnHome();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_ARCD_19987_CheckGuardianCannotPerformAnyAction",
                    "Error on IOS_UPM_ARCD_19987_CheckGuardianCannotPerformAnyAction: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

