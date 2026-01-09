package Tests.IOS.SuperApp.NwSanity;


import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17389_LB_Place_Sukuk_Buy_order extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_17389_LB_Place_Sukuk_Buy_order")
    public void LB_Place_Sukuk_Buy_order() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17389_LB_Place_Sukuk_Buy_order", scriptname);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver).clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sukukSymbol"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver).enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sukukQty"))
//                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","sukukPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal");
            reportManager.closeSurvey();
            new TradePadSaudiPage(driver).clickOnNotNowBtn()
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            reportManager.closeSurvey();
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "LB  Place Sukuk Buy Order",
                    "Error on Place Sukuk Buy Order: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}

