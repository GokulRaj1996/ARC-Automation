package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17649_IB_Trade_Buy_LimitOrder extends BaseTest {

    @Test(description = "buyIBLimitOrder",groups = {"regression"})
    public void buyIBLimitOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Buy_Limit_international_Order", scriptName);
            new TopBar(driver).checkAndSelectProduct("all products");
            new Footer(driver).clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .selectStock("1");
//                    .clickOnTradeBtn("IB");
            new TradePadInternational(driver)
                    .clickOnQtyPlusBtn()
                    .clickOnPricePlusBtn()
//                    .selectPostMarketSession()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Buy Limit international Order",
                    "Error on Verify Buy Limit international Order: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
