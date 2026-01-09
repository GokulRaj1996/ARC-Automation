package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17514_IB_Trade_OrderFunctionalityFromQuickNavigation extends BaseTest {

    @Test(description = "IOS_ASA_17514_IB_Trade_OrderFunctionalityFromQuickNavigation")
    public void IB_Trade_OrderFunctionalityFromQuickNavigatio() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17514_IB_Trade_OrderFunctionalityFromQuickNavigation", this.getClass().getSimpleName());
            new TopBar(driver).checkAndSelectProduct("all products");
            new Footer(driver).clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .selectStock("1");
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .clickOnMarketPriceTab()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
            new OrdersPage(driver).clickOnInternationalTab().clickOnActiveTab().validateActiveIBOrder();

//            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17514_IB_Trade_OrderFunctionalityFromQuickNavigation", "Error on Verify IOS_ASA_17514_IB_Trade_OrderFunctionalityFromQuickNavigation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
