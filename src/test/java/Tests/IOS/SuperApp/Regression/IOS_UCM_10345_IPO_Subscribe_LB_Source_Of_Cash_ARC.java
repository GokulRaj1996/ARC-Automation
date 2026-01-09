package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_UCM_10345_IPO_Subscribe_LB_Source_Of_Cash_ARC extends BaseTest {

    @Test(description = "IOS_UCM_10345_IPO_Subscribe_LB_Source_Of_Cash_ARC")
    public void IPO_Subscribe_LB_Source_Of_Cash_ARC() {
        try {
            ReportManager.CreateResultFile("IOS_UCM_10346_IPO_Subscribe_LB_Source_Of_Cash_ARC", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnSaudiMarketTab()
                    //.clickOnSMViewMore()
                    .clickOnIpoServicesBtn()
                    .clickOnIpocompany()
                    .clickOnIpoSource()
                    .clickOnIpoDest()
                    .clickOnCheckBox()
                    .clickOnconfirmIPO()
                    .clickOnGoHome();
            new LoginPage(driver).enterOtp();
            BaseTest.executionStatus = "Success";
            // Back to home
//            new TopBar(driver).clickOnBackBtn();
           // new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_IPO_Subscribe_LB_Source_Of_Cash_ARC",
                    "Error on IOS_ASA_IPO_Subscribe_LB_Source_Of_Cash_ARC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
