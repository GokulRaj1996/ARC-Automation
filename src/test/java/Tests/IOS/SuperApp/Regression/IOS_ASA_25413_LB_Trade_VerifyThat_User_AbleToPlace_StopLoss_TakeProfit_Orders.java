package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25413_LB_Trade_VerifyThat_User_AbleToPlace_StopLoss_TakeProfit_Orders extends BaseTest {

    @Test(priority = 1)
    public void LB_Trade_VerifyThat_User_AbleToPlace_StopLoss_TakeProfit_Orders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("LB_Trade_VerifyThat_User_AbleToPlace_StopLoss_TakeProfit_Orders", scriptname);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSaudiTab()
                    .searchAndClickOnStock("1040")
                    .clickOnSellBtn();
            new TradePadSaudiPage(driver).enterStockQuantity("1")
                    .selectOrderType("StopLoss")
                    .selectOrderType("takeProfit");
            BaseTest.executionStatus = "Success";
            //BackToHome
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Trade_VerifyThat_User_AbleToPlace_StopLoss_TakeProfit_Orders", "Error on LB_Trade_VerifyThat_User_AbleToPlace_StopLoss_TakeProfit_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
