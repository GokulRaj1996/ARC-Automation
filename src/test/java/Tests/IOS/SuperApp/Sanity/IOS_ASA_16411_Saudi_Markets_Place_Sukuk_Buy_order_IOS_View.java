package Tests.IOS.SuperApp.Sanity;


import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.SanityPages.ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View;
import Pages.Superapp.IOS.TradePadSaudiPage;
import org.testng.annotations.Test;


import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View extends BaseTest {

    ReportManager reportManager;

    @Test(priority = 1)
    public void sukuk_place_buy() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData", "sukukSymbol"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData", "sukukQty"))
                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData", "sukukPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Saudi Market Trade Place Sukuk Buy Order",
                    "Error on Place Sukuk Buy Order: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}