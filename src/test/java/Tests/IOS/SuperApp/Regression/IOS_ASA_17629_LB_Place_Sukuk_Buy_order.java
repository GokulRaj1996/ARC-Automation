package Tests.IOS.SuperApp.Regression;


import Helper.JsonReaderutils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17629_LB_Place_Sukuk_Buy_order extends BaseTest {
    ReportManager reportManager;
    @Test(description = "IOS_ASA_17629_LB_Place_Sukuk_Buy_order")
    public void LB_Place_Sukuk_Buy_order() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_17629_LB_Place_Sukuk_Buy_order", scriptname);
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","sukukSymbol"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver)
                    .enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","sukukQty"))
                    .enterLimitPrice(JsonReaderutils.getValueByKey("IOSData","sukukPrice"))
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn("normal")
                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_17629_LB_Place_Sukuk_Buy_order",
                    "Error on IOS_ASA_17629_LB_Place_Sukuk_Buy_order: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}

