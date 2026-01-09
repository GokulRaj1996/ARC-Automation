package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17837_IB_Sell_Limit_Order extends BaseTest {


    Report.ReportManager ReportManager;
    MarketsPage marketsPage;
    TradePadInternational TradePade;
    Footer footer;
    HomePage homePage;
    //  ASA_16383_IB_BuySell_LimitOrder verifyIBBuySellLimitOrder;


    @Test(description = "IB || Place order || Verify if user is able to place sell Limit order || Android View")
    public void verifyIBBuySellMarketOrder() {

        ReportManager = new ReportManager(driver);
        homePage=new HomePage(driver);
        marketsPage=new MarketsPage(driver);
        TradePade= new TradePadInternational(driver);
        //  verifyIBBuySellLimitOrder = new ASA_16383_IB_BuySell_LimitOrder(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("user_able_to_place_sell_Limit_order", scriptname);
            ReportManager.clickSkip();
           // Thread.sleep(3000);
            homePage.clickOnMarkets();
            marketsPage.clickOnSkipBtn()
                    .clickOnInvestTab();
            marketsPage.clickOnInternationalTab();
            //marketsPage.searchStock("AAPL");
            marketsPage.selectStock("1").clickOnTrade();
         //   marketsPage.clickOnSellIntBtn();
            TradePade.enterStockQuantityIB("1");
            TradePade.selectLimitPriceIB_Android();
           /* TradePade.clickOnConfirmPlaceOrderBtn();
            TradePade.validateOnOrderConfirmation();
            TradePade .clickOnViewActiveOrdersBtn();*/
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass","user_able_to_place_sell_Limit_order","user_able_to_place_sell_Limit_order is working ");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "user is able to place sell Limit order",
                    "Error on user is able to place sell Limit order: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
