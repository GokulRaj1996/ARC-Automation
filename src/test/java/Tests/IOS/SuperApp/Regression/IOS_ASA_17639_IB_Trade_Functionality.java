package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17639_IB_Trade_Functionality extends BaseTest {

    @Test(description = "InternationalTrade")
    public void InternationalTrade() throws Exception {
        try {
            ReportManager.CreateResultFile("InternationalTrade", this.getClass().getSimpleName());
            new Footer(driver).clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .selectStock("1");
            new TradePadInternational(driver).clickOnQtyPlusBtn()
                    .clickOnMarketPriceTab()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnViewActiveOrdersBtn();
//            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "InternationalTrade", "Error on Verify InternationalTrade: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
