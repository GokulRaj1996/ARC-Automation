package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25415_LB_Trade_StopLoss_TakeProfit_checkUserAbleToEnterValidParameter extends BaseTest {
    ReportManager reportManager;
    @Test(priority = 1)
    public void LB_Trade_StopLoss_TakeProfit_checkUserAbleToEnterValidParameter() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25415_LB_Trade_StopLoss_TakeProfit_checkUserAbleToEnterValidParameter", scriptname);
//            new Footer(driver).clickOnDiscover();
//            new DiscoverPage(driver).clickOnMyPortfoliosLB();
//            new PortfoliosPage(driver)
//                    .moveToPortfolios().clickOnSaudiPortfolio();
//            new SaudiPortfolioPage(driver).clickOnSellBtn();
//            new TradePadSaudiPage(driver).clickOnMinusBtn().selectOrderType("StopLoss").enterActivationPrice("12.5555").clickAnyWhere()
//                    .verifyActivationPriceInput()
//                    .selectOrderType("takeProfit").enterActivationPrice("30.5555").clickAnyWhere().verifyActivationPriceInput();
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData", "sellStock"))
                    .clickOnSellBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData", "sellQty"))
//                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData", "sellPrice"))
                     .selectOrderType("takeProfit")
                    .enterActivationPrice("120.22699")
                    .clickOnPlaceOrderBtn()
                    .validateActivationPriceValue("120.22")
                    .clickOnCancelSendOrderLB();
            //BackToHome
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25415_LB_Trade_StopLoss_TakeProfit_checkUserAbleToEnterValidParameter", "Error on IOS_ASA_25415_LB_Trade_StopLoss_TakeProfit_checkUserAbleToEnterValidParameter: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
