package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17656_user_navigate_portfolio_from_Discover_page extends BaseTest {

    Report.ReportManager ReportManager;
    //HomePage homePage;
    Footer footer;
    DiscoverPage discover;
    InvestPortfolioPage investPortfolioPage;
    PortfoliosPage portfolio;
    MarketsPage marketsPage;
    @Test(description = "LB || Portfolio || To Verify user is able to navigate portfolio from Discover page || Android")
    public void DiscoverToInternational() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        footer = new Footer(driver);
        discover=new DiscoverPage(driver);
        marketsPage=new MarketsPage(driver);
        portfolio=new PortfoliosPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17656_User_able_to_navigate_portfolio_from_Discover_page", scriptname);
            footer.clickOnDiscover();  //discover.clickGotit();
            discover.clickonMyPortfolio();
           // portfolio.verifySaudi_fields();
            BaseTest.executionStatus="Success";
            Report.ReportManager.TestCaseExecutiveSummary();
            ReportManager.LogResult("micPass", "Navigate from Discover to Portfolio", "Navigate from Discover to Portfolio is working as expected");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Navigate from Discover to Portfolio", "Navigate from Discover to Portfolio is not working as expected");
            e.printStackTrace();
        }


    }

}
