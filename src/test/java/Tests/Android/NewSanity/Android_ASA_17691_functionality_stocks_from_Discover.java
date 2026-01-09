package Tests.Android.NewSanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17691_functionality_stocks_from_Discover extends BaseTest {
    Report.ReportManager ReportManager;
    Footer footer;
    DiscoverPage discover;
    MarketsPage marketPage;
    HomePage homepage;
    @Test(description = "To_verify_functionality_stocks_from_Discover_Android")
    public void DiscoverToInternational() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        footer = new Footer(driver);
        discover=new DiscoverPage(driver);
        marketPage=new MarketsPage(driver);
        homepage=new HomePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("user_is_able_to_Fund_Out_from_AM_Portfolio", scriptname);
            footer.clickOnDiscover();
            discover.clickOnInternational();
            discover.click_IB_explore_stocks();
            //discover.clickOnSkipBtn();
           // Report.ReportManager.clickSkip();
            marketPage.verifyIBFields();
            //portfolio.scrollToInternationalPortfolio("0");
            // portfolio.verifyIB_fields();
            BaseTest.executionStatus="Success";
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
            ReportManager.LogResult("micPass", "user_is_able_to_Fund_Out_from_AM_Portfolio", "user_is_able_to_Fund_Out_from_AM_Portfolio is working as expected");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "vuser_is_able_to_Fund_Out_from_AM_Portfolio", "user_is_able_to_Fund_Out_from_AM_Portfolio not working as expected");
            e.printStackTrace();
        }


    }





}
