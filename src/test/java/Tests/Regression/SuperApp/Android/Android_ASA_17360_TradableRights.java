package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17360_TradableRights extends BaseTest {
    SuperAppLogin superapplogin;
    DiscoverPage discoverPage;
    SaudiPortfolioPage saudiPortfolioPage;
    Footer footer;
    TradableRightsPage tradableRightsPage;
ReportManager ReportManager;

    @Test(priority = 1)
    public void tradablerights() {
        discoverPage = new DiscoverPage(driver);
        saudiPortfolioPage = new SaudiPortfolioPage(driver);
        footer = new Footer(driver);
        tradableRightsPage=new TradableRightsPage(driver);
        superapplogin = new SuperAppLogin(driver);
        ReportManager=new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Regression_ASA_17360_TradableRights", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            footer.clickOnDiscover();
            discoverPage.click_SM_Portfolio();
            saudiPortfolioPage.selectPortfolio()
                    .clcikthreeDotbutton()
                    .selectTradableRights();
            tradableRightsPage.verifyTradableRightsScreenDisplay();
            BaseTest.executionStatus="Success";
          //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_TradableRights",
                    "Error on Verify_TradableRights: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

