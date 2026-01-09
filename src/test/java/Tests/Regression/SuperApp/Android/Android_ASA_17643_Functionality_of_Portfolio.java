package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.PortfoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17643_Functionality_of_Portfolio extends BaseTest {
    ReportManager ReportManager;
    //HomePage homePage;
    Footer footer;
    DiscoverPage discover;
    InvestPortfolioPage investPortfolioPage;
    PortfoliosPage portfolio;
    @Test(description = "To_verify_functionality_portfolio_Android_View")
    public void Functionality_of_portfolio() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        footer = new Footer(driver);
        discover=new DiscoverPage(driver);
        portfolio=new PortfoliosPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Functionality_of_portfolio", scriptname);
            portfolio.clickOnInvestFunds();
            portfolio.clickOnInternPortfolios();
            portfolio.IB_fields("0");
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Functionality_of_portfolio", "Functionality_of_portfolio_executed");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "functionality of portfolio", "functionality of portfolio is not executed");
            e.printStackTrace();
        }


    }

}
