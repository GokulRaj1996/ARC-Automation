package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17083_International_Verify_HomePortfolio extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IB|| Portfolio || To verify the functionality of portfolio from home screen || IOS View || ASA-17083")
    public void verifyOnInternationalHomePortfolio() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_the_functionality_of_portfolio_from_home_screen_IOS View_ASA_17083", scriptname);
            new HomePage(driver).clickOnInternationalPortfolioIOS();
            new TopBar(driver).verifyOnAppBar();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail", "verify the functionality of portfolio from home screen || IOS View || ASA-17083",
                    "Error on verify the functionality of portfolio from home screen || IOS View || ASA-17083: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
