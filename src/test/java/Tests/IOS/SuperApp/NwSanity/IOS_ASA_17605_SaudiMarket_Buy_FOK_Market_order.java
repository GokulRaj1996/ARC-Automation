package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17605_SaudiMarket_Buy_FOK_Market_order extends BaseTest {
    ReportManager reportManager;
    @Test(description = "buyFokMarketOrder",
    groups = {"regression"})
    public void buyFokMarketOrder() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("buyFokMarketOrder", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSMViewMore()
                    .clickOnExploreSaudiStocksIOS();
            new MarketsPage(driver)
                    .searchAndClickOnStock("1140")
                    .clickOnTradeBtn("LB");
            new TradePadSaudiPage(driver)
                    .enterStockQuantity("1")
                    .selectMarketPrice()
                    .selectFillOrKill()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "buyFokMarketOrder",
                    "Error on buyFokMarketOrder: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
