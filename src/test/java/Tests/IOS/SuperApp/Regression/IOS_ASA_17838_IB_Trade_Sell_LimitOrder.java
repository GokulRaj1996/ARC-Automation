package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17838_IB_Trade_Sell_LimitOrder extends BaseTest {
    @Test(description = "IB || Place order || Verify if user is able to place sell Limit order || IOS View",groups = {"regression"})
    public void sellIntMarketOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17838_IB_Trade_Sell_LimitOrder", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver)
                    .clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnInternationalTab()
                    .clickOnExploreStocksBtnIOS();
            new MarketsPage(driver)
                    .selectStock("1")
                    .clickOnTradeBtn("IB");
            new TradePadInternational(driver)
                    .clickOnSellBtn()
                    .enterStockQuantity("1")
//                    .enterStockPriceIOS("189")
                    .clickOnSellOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";

//            new TradePadInternational(driver).buyOrderWithDefaultSession();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17838_IB_Trade_Sell_LimitOrder", "Error on IOS_ASA_17838_IB_Trade_Sell_LimitOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
