package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.apache.commons.compress.harmony.pack200.BandSet;
import org.testng.annotations.Test;

public class Android_ASA_17617_Verify_User_navigate_portfolio_Discover_page extends BaseTest {
    ReportManager ReportManager;
    //HomePage homePage;
    Footer footer;
    DiscoverPage discover;
    InvestPortfolioPage investPortfolioPage;
    MarketsPage market;
    @Test(description = "Verify user is able to navigate portfolio from Discover page")
    public void DiscoverToPortfolio() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        footer = new Footer(driver);
        discover=new DiscoverPage(driver);
        investPortfolioPage=new InvestPortfolioPage(driver);
        market=new MarketsPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_user_able_navigate_portfolio_from_Discover_page",scriptname);
           // Thread.sleep(2000);
            footer.clickOnDiscover();
           //discover.clickGotit();
            discover
                    .clickOnExploreFundsBtn();
            //Report.ReportManager.clickSkip();
            investPortfolioPage.clickSmartInvestment();
            investPortfolioPage.clickFirstPortfolio();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify user is able to navigate portfolio from Discover page", "Verify user is able to navigate portfolio from Discover page");
            //Report.ReportManager.navigatetoHome();
            Report.ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify user is able to navigate portfolio from Discover page", "Error on Verify user is able to navigate portfolio from Discover page");
            e.printStackTrace();
        }


    }


}
