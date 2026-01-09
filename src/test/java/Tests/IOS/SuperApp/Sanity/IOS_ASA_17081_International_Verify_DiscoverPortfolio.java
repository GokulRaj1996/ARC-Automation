package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17081_International_Verify_DiscoverPortfolio extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "IB || Portfolio || To verify the functionality of portfolio from Discover tab || IOS View || ASA-17081")
    public void verifyOnInternationalDiscoverPortfolio() {
    	ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("verify_the_functionality_of_portfolio_from_Discover_tab_IOS_ASA_17081", scriptname);
            new Footer(driver).clickOnDiscover();
            Report.ReportManager.clickGotit();
            new DiscoverPage(driver)
                    .scrollAndClickOnMyIntPortfolios();
            new TopBar(driver).verifyOnAppBar();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail", "verify the functionality of portfolio from Discover tab || IOS View || ASA-17081",
                    "Error on verify the functionality of portfolio from Discover tab || IOS View || ASA-17081: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
