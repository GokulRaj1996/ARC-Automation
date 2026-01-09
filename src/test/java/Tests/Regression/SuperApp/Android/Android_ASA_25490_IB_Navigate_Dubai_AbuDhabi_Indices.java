package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_25490_IB_Navigate_Dubai_AbuDhabi_Indices extends BaseTest{

    ReportManager ReportManager;
    DiscoverPage discover;
    Footer footer;
    InternationalTradePage internationalTradePage;

    @Test(priority = 1)
    public void verify_IB_Navigate_Dubai_AbuDhabi_Indices() {

        ReportManager = new ReportManager(driver);
        footer =new Footer(driver);
        discover=new DiscoverPage(driver);
        internationalTradePage = new InternationalTradePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_Android_ASA_25490_IB_Navigate_Dubai_AbuDhabi_Indices", scriptname);
            footer.clickOnTradeBtn("Global");
            internationalTradePage.clickOnDubaiTab();
            internationalTradePage.clickOnAbuDhabiTab();

            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Home_to_Portfolio", "Home_to_Portfolio");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify user is able to navigate to Dubai and AbuDhabi indices ", "To Verify user is able to navigate to Dubai and AbuDhabi indices /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}



