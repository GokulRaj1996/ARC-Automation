package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17242_LB_Sell_Order_Different_Validity extends BaseTest {

    @Test(description = "IOS_ASA_17242_LB_Sell_Order_Different_Validity")
    public void SellMarketOrder() throws InterruptedException {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17242_LB_Sell_Order_Different_Validity", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickAllStocks()
                    .searchAndClickOnStock("1030")
                    .clickOnSell();
            new TradePadSaudiPage(driver)
                    .selectMarketPrice()
                    .enterStockQuantity("16000")
                    .validateWarningMssgNoStocks()
                    .validateSellBTNIsDisabled()
                    // place till date order
                    .enterStockQuantity("1")
                    .clickOnValidity_DropDown()
                    .selectValidity(1)
                    //.clickselectToday()
                    .selectDate()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .clickOnPlaceAnotherOrderBtn()
                    // place till cancellation order
                    .enterStockQuantity("1")
                    .clickOnValidity_DropDown()
                    .selectValidity(2)
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .clickOnPlaceAnotherOrderBtn()
                    // place FOK order
                    .enterStockQuantity("1")
                    .clickOnValidity_DropDown()
                    .selectValidity(3)
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .clickOnPlaceAnotherOrderBtn()
                    // place immediate or cancel order
                    .enterStockQuantity("1")
                    .clickOnValidity_DropDown()
                    .selectValidity(4)
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .clickOnViewActiveOrdersBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17242_LB_Sell_Order_Different_Validity",
                    "Error on IOS_ASA_17242_LB_Sell_Order_Different_Validity: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
