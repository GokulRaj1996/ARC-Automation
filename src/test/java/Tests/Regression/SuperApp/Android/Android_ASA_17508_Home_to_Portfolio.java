package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17508_Home_to_Portfolio extends BaseTest {

    ReportManager ReportManager;
    DiscoverPage discover;
    Footer footer;

    @Test(description = "Verify_user_able_to_navigate_portfolio_from_homepage")
    public void hometoPortfolio() {
        ReportManager = new ReportManager(driver);
        footer =new Footer(driver);
        discover=new DiscoverPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_user_able_to_navigate_portfolio_from_homepage",scriptname);
            footer.clickOnDiscover();
            ReportManager.clickGotit();
            footer.clickOnPorfolios();
            //footer.clickOnPorfolios_validate();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Home_to_Portfolio", "Home_to_Portfolio");
           //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify user is able to navigate portfolio from home page", "To Verify user is able to navigate portfolio from home page /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}


