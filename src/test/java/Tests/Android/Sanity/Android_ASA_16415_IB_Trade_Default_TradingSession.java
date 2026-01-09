package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_16415_IB_Trade_Default_TradingSession extends BaseTest {
    Report.ReportManager ReportManager;

    @Test(description = "IB || Trade || Check order placement without selecting trading session || Android view || ASA-16415")
    public void buyOrder() throws MessagingException, InterruptedException {
        String scriptname = this.getClass().getSimpleName();

        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Verify buy limit order with default session || ASA-16415",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                    .clickOnExploreStocksBtn();
            new MarketsPage(driver).clickOnSkipBtn()
                    .selectStock("0").clickOnTrade()
                    .clickOnBuyStockBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .enterStockPrice("196")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail","Verify buy limit order with default session","Error on Verify buy limit order with default session: /n"+e.getMessage());
            e.printStackTrace();

        }

    }



}
