package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25594_IB_Check_Place_Order_On_Compare_Stocks extends BaseTest {

    @Test(description = "IOS_ASA_25594_IB_Check_Place_Order_On_Compare_Stocks")
    public void verifyOnIBCompareStocks() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("IOS_ASA_25594_IB_Check_Place_Order_On_Compare_Stocks", scriptName);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInternationalTab()
                    .clickOnStock("1")
                    .clickOnSaudiStockDetails("1");
            new StockDetailsPage(driver).clickOnCompareBtn();
            new TradePadInternational(driver).clickOnStock("2");
            new CompareStocksPage(driver).verifyOnPlaceOrderBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn()
                    .clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "IOS_ASA_25594_IB_Check_Place_Order_On_Compare_Stocks",
                    "Error on IOS_ASA_25594_IB_Check_Place_Order_On_Compare_Stocks: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
