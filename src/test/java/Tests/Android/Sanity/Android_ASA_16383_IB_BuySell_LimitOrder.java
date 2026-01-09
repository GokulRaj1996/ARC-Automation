package Tests.Android.Sanity;


import Helper.JsonReaderutils;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_16383_IB_BuySell_LimitOrder extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

  //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;

    @Test(priority = 1)
    public void verifyIBBuySellLimitOrder() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
      //  verifyIBBuySellLimitOrder = new ASA_16383_IB_BuySell_LimitOrder(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
        	ReportManager.CreateResultFile("Verify_IB_BuySell_LimitOrder",scriptname);
            new Footer(driver).clickOnMarkets();
            ReportManager.clickSkip();
            new MarketsPage(driver).clickOnInternationalTab()
            		.clickOnIBRefreshButton()
                    .selectStock("1").clickOnTrade();
                    //.searchAndClickOnStock(JsonReaderutils.getValueByKey("Testdata","ShareSymbl"))
                   // .clickSell_button();
            new TradePadInternational(driver).enterStockQuantityIB(JsonReaderutils.getValueByKey("Testdata","stockQuantity"))
            		.selectLimitPriceIB()
                    .clickOnPlaceOrderBtnIB()
                    .clickOnConfirmPlaceOrderBtnIB()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
                        BaseTest.executionStatus="Success";
        new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_BuySell_LimitOrder",
                    "Error on Verify_IB_BuySell_LimitOrder: /n" + e.getMessage());
            e.printStackTrace();

        }
    }






}
