package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17838_IB_Trade_Sell_LimitOrder extends BaseTest {
    @Test(description = "IB || Place order || Verify if user is able to place sell Limit order || IOS View",groups = {"regression"})
    public void sellIntMarketOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Sell_Limit_international_Order_IOS_ASA_17624", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInternationalTab()
                    .clickOnExploreStocksBtnIOS();
            new MarketsPage(driver)
                    .selectStock("1")
                    .clickOnTradeBtn("IB");
            new TradePadInternational(driver).clickOnSellBtn()
                    .clickOnQtyPlusBtn()
//                    .enterStockPriceIOS("189")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";

//            new TradePadInternational(driver).buyOrderWithDefaultSession();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Sell Limit international Order || IOS view || ASA-17624", "Error on Verify Sell Limit international Order || IOS view || ASA-17624: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
