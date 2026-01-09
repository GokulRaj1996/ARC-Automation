package Tests.Android.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17145_IB_Sell_MarketOrder extends BaseTest {
    ReportManager reportManager;

    @Test(description = "International Brokerage || Place Order || Verify if user is able to place (Sell) market order - Android view || ASA-17145")
    public void sellInternationalMarketOrder() throws MessagingException, InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_International_Sell_Market_Order",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                    .clickOnExploreStocksBtn();
            new MarketsPage(driver).clickOnSkipBtn()
                    .selectStock(JsonReaderutils.getValueByKey("Testdata","selectHolding"))
                    .clickOnTrade()
                    .clickOnSellBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .clickOnMarketPriceTab()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        }catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_International_Sell_Market_Order",
                    "Error on Verify_International_Sell_Market_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }



}
