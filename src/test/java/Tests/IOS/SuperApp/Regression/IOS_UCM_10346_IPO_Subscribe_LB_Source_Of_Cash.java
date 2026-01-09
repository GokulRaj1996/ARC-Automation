package Tests.IOS.SuperApp.Regression;

import Helper.utils;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_UCM_10346_IPO_Subscribe_LB_Source_Of_Cash extends BaseTest {

    @Test(description = "IOS_UCM_10346_IPO_Subscribe_LB_Source_Of_Cash")
    public void IPO_Subscribe_LB_Source_Of_Cash() {
        try {
            ReportManager.CreateResultFile("IOS_UCM_10346_IPO_Subscribe_LB_Source_Of_Cash", this.getClass().getSimpleName());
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
            // Back to home
//            new TopBar(driver).clickOnBackBtn();
            //new Footer(driver).clickOnHome();
            utils.tapByLocation(driver,205,847);
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UCM_10346_IPO_Subscribe_LB_Source_Of_Cash",
                    "Error on IOS_UCM_10346_IPO_Subscribe_LB_Source_Of_Cash: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
