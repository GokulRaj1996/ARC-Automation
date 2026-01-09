package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.Android.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17509_functionality_trade_from_side_menu extends BaseTest {

    ReportManager ReportManager;
    //HomePage homePage;
    Footer footer;
    InternationalTradePage intlpage;
    DiscoverPage discoverpage;
    @Test(description = "To_verify_functionality_of_trade_from_side_menu")
    public void functionality_trade_from_side_menu() {
        ReportManager = new ReportManager(driver);
        footer =new Footer(driver);
        intlpage = new InternationalTradePage(driver);
        discoverpage=new DiscoverPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("functionality_of_trade_from_side_menu",scriptname);
            footer.clickOnDiscover();
            discoverpage.clickOnInternational();
            discoverpage.click_IB_explore_stocks();
             new MarketsPage(driver)
                  // .ClickOnPopular()
                   .searchAndselect("AAPL")
                   .clickOnTrade()
                   .enterStockQuantity1("1")
                   .clickOnPlaceOrderBtn()
                   .clickOnConfirmBtn();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "functionality_of_trade_from_side_menu", "functionality_of_trade_from_side_menu");
            /*unable to trade IB*/
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "functionality of trade from side menu ", "error on functionality of trade from side menu /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
