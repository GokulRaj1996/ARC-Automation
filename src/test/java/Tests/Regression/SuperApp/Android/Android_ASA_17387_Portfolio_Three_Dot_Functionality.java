package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17387_Portfolio_Three_Dot_Functionality extends BaseTest{

    ReportManager ReportManager;
    DiscoverPage discover;
    Footer footer;
    PortfoliosPage portfoliosPage;

    @Test(priority = 1)
    public void verify_ThreeDot_Functionality() {

        ReportManager = new ReportManager(driver);
        footer =new Footer(driver);
        discover=new DiscoverPage(driver);
        portfoliosPage = new PortfoliosPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_Android_ASA-17387_Portfolio_Three_Dot_Functionality", scriptname);
            footer.clickOnDiscover();
            discover.clickOnMyPortfoliosBtn();
            portfoliosPage.clickOnPortfolio1();
            portfoliosPage.verifyPortfolioHoldings();
            portfoliosPage.clickOnThreeDotsBtn();
            portfoliosPage.verifyPortfolioActions();
            portfoliosPage.enterNewPortfolioName("Test Automation 5");
            portfoliosPage.createNewWatchlist("Testing");


            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Three_Dot_Functionality", "Three_Dot_Functionality");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify three dor functionality", "To Verify three dot functionality /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
