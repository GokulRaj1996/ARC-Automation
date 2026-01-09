package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17640_Portfolio_from_Home_screen extends BaseTest {
    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    PortfoliosPage portfolio;
    MarketsPage marketPage;
    TradePadSaudiPage TradePage;

    @Test(description = "To_verify_functionality_portfolio_from_home_screen_Android_View")

    public void portfolioFromHome_screen() {
        ReportManager = new ReportManager(driver);
        portfolio=new PortfoliosPage(driver);
        marketPage = new MarketsPage(driver);
        TradePage = new TradePadSaudiPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_functionality_of_portfolio_from_home_screen", scriptname);
            portfolio.clickOnInvestFunds();
            portfolio.clickOnInternationalTab();
            portfolio.IB_fields("0");
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "functionality of portfolio from home screen", "functionality of portfolio from home screen is executed Successfully");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "functionality of portfolio from home screen is not executed /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}