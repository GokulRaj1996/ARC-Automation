package Tests.Android.Sanity;


import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.Survey;
import Pages.Superapp.Android.TradePadInternational;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16373_IB_BuySell_MarketOrder extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;

    @Test(priority = 1)
    public void verifyIBBuySellMarketOrder() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        //  verifyIBBuySellLimitOrder = new ASA_16383_IB_BuySell_LimitOrder(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
        	Report.ReportManager.CreateResultFile("Verify_IB_BuySell_MarketOrder",scriptname);
            new Footer(driver).clickOnMarkets();
            Report.ReportManager.clickSkip();
            new MarketsPage(driver).clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                    .selectStock("1").clickOnTrade();//.clickSell_button();
            new TradePadInternational(driver).enterStockQuantityIB("1")
                    .selectMarketPriceIB()
                    .clickOnPlaceOrderBtnIB()
                    .clickOnConfirmPlaceOrderBtnIB()
                    .validateOnOrderConfirmation()
                    .clickOnViewActiveOrdersBtn();
            new Survey(driver).closeSurvey();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_BuySell_MarketOrder",
                    "Error on Verify_IB_BuySell_MarketOrder: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
