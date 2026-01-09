package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.PortfoliosPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29101_Portofolio_Navigation extends BaseTest {
    Report.ReportManager ReportManager;
    //HomePage homePage;
    Footer footer;
    DiscoverPage discover;
    InvestPortfolioPage investPortfolioPage;
    PortfoliosPage portfolio;
    @Test(description = "Verify Portfolio Navigation || Android View")
    public void Functionality_of_portfolio() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        footer = new Footer(driver);
        discover=new DiscoverPage(driver);
        portfolio=new PortfoliosPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Portofolio_Navigation", scriptname);
            footer.clickOnDiscover();
            discover.clickonMyPortfolio();
            portfolio.clickOnInvestFunds();
            portfolio.clickOnInternationalPortfolios();
            portfolio.scrollToInternationalPortfolio("0");
            portfolio.IB_fields("0");
            BaseTest.executionStatus="Success";
            Report.ReportManager.TestCaseExecutiveSummary();
            ReportManager.LogResult("micPass", "Verify_Portofolio_Navigation", "Verify_Portofolio_Navigation is executed");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Portofolio_Navigation", "Verify_Portofolio_Navigation is not executed");
            e.printStackTrace();
        }


    }

}
