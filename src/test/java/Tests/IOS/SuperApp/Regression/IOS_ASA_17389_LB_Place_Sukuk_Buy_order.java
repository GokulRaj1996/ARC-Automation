package Tests.IOS.SuperApp.Regression;


import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17389_LB_Place_Sukuk_Buy_order extends BaseTest {
    @Test(description = "IOS_ASA_17389_LB_Place_Sukuk_Buy_order")
    public void LB_Place_Sukuk_Buy_order() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17389_LB_Place_Sukuk_Buy_order", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sukukSymbol"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sukukQty"))
                    .enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sukukQty"))
                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","sukukPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal");
            ReportManager.closeSurvey();
            new TradePadSaudiPage(driver).clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB  Place Sukuk Buy Order",
                    "Error on Place Sukuk Buy Order: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}

