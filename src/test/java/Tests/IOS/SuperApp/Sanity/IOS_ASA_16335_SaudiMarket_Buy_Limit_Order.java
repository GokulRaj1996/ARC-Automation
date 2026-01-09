package Tests.IOS.SuperApp.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16335_SaudiMarket_Buy_Limit_Order extends BaseTest {

    @Test(description = "IOS_ASA_16335_SaudiMarket_Buy_Limit_Order")
    public void buyLimitOrder() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_16335_SaudiMarket_Buy_Limit_Order", scriptname);
            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","buyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","buyPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .validateOnOrderConfirmation()
                    .clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Local_Buy_Limit_Order",
                    "Error on Verify_Local_Buy_Limit_Order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}