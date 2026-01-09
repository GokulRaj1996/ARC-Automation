package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29383_LB_Adding_Trade_Button extends BaseTest {
    @Test(description = "IOS_ASA_29383_LB_Adding_Trade_Button")
    public void LB_Adding_Trade_Button() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29383_LB_Adding_Trade_Button", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .searchAndClickOnStock("1140")
                    .clickOnTradeBtn("LB");
           /* new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnViewActiveOrdersBtn();*/
            // BackToHome
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Price_Limit_FarAway_From_Stock_Price_Range",
                    "Error on LB_Price_Limit_FarAway_From_Stock_Price_Range: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
