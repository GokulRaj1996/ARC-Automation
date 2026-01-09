package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.SanityPages.ASA_16402_Save_Prefered_Portfolio;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17351_Download_PortfolioDetails extends BaseTest {
    SuperAppLogin superapplogin;
    DiscoverPage discoverPage;
    SaudiPortfolioPage saudiPortfolioPage;
    Footer footer;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void downloadPortfolioDetails() {
        discoverPage = new DiscoverPage(driver);
        saudiPortfolioPage = new SaudiPortfolioPage(driver);
        footer = new Footer(driver);
        superapplogin = new SuperAppLogin(driver);
        ReportManager=new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Regression_ASA_17351_DownloadPortFolio", scriptname);
            // superapplogin.appLogin();;
            ///	save_prefered_portfolio.saudi_market_saved_prefered_portfolio();
            footer.clickOnDiscover();
            discoverPage.click_SM_Portfolio();
            saudiPortfolioPage.selectPortfolio()
                    .clcikthreeDotbutton()
                    .selectDownloadOption(0);
            BaseTest.executionStatus="Success";
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Download Portfolio",
                    "Error on Verify_Download Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}

