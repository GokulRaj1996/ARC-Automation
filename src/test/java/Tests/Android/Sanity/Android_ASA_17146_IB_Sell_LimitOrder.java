package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17146_IB_Sell_LimitOrder extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IB || Place order || Verify if user is able to place (Sell) Limit order || Android View || ASA-17146")
    public void sellInternationalLimitOrder() throws MessagingException, InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_International_Sell_Limit_Order",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                    .clickOnExploreStocksBtn();
            new MarketsPage(driver).clickOnSkipBtn()
                    .selectStock("0")
                   .clickOnBuyStockBtn();
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn()
                    .validateSuccessTxt();
            ReportManager.TestCaseExecutiveSummary();
        }catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_International_Sell_Limit_Order",
                    "Error on Verify_International_Sell_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }



}
