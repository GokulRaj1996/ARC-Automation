package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17524_IB_Trade_Insufficient_Cash_LimitOrder extends BaseTest {

    @Test(description = "IOS_ASA_17524_IB_Trade_Insufficient_Cash_LimitOrder",groups = {"regression"})
    public void insufficientCashMarketOrder() throws Exception {
        String scriptName = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("IOS_ASA_17524_IB_Trade_Insufficient_Cash_LimitOrder", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnTradeBtn("Global");
            new MarketsPage(driver)
                    .selectStock("4");;
            new TradePadInternational(driver)
                    .enterStockQuantityIOS("999999")
                    //.enterStockPriceIOS(JsonReaderutils.getValueByKey("IOSData","lcidPrice"))
                    .verifyInsufficientTxt();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackTradeBtn();
//            new Footer(driver).clickOnHome();
            //new TopBar(driver).verifyOnHomeScreen();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17524_IB_Trade_Insufficient_Cash_LimitOrder",
                    "Error on IOS_ASA_17524_IB_Trade_Insufficient_Cash_LimitOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
