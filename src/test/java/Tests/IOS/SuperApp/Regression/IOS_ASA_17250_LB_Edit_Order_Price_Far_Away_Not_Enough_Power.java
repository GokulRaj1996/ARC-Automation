package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17250_LB_Edit_Order_Price_Far_Away_Not_Enough_Power extends BaseTest {
    @Test(description = "IOS_ASA_17250_LB_Price_Limit_FarAway_From_Stock_Price_Range")
    public void Edit_Order_Price_Far_Away_Not_Enough_Power() throws Exception {
        try {
            ReportManager.CreateResultFile("LB_Price_Limit_FarAway_From_Stock_Price_Range", this.getClass().getSimpleName());
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .searchAndClickOnStock("1030")
                    .clickOnTradeBtn("LB");
            new TradePadSaudiPage(driver)
                    .enterStockQuantity("1")
                    .selectMarketPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnViewActiveOrdersBtn();
                    new OrdersPage(driver)
                            .clickOnEditBtn();
            new TradePadSaudiPage(driver)
                    .enterLimitPrice("5000")
                    .clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn()
                    .verifyOnErrorMsg("Price limit is too far away from market price.")
                    .clickOkbtn()
                   // .clickOnViewActiveOrdersBtn()
                    .clickOnEditBtn()
                    .enterStockQuantityLB("99999999999999")
                    .clickOnPlaceOrderBtn()
                    .ValidateWarningMsgExist()
                    .clickOnAdjustAmountBtn();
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
