package Tests.Android.NewSanity;

import Pages.Superapp.Android.*;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17606_Place_Sukuk_Buy_Order extends BaseTest {
    SuperAppLogin superapplogin;
    SukukOrderPage sukuk_order;

    @Test(description = "LB || Trade || Place Sukuk Buy order || Android")
    public void sukuk_place_buy()
    {
        sukuk_order=new SukukOrderPage(driver);
        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Place_Sukuk_Buy_order_Android", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .clickOnSukukBtn()
                    .searchAndClickOnStock("5252");
            new TradePadSaudiPage(driver).enterStockQuantity("1000")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation();


           // sukuk_order.place_sukuk();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Place_Sukuk_Buy_order_Android", "Place_Sukuk_Buy_order_Android is working");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        }
        catch (Exception e) {
            ReportManager.LogResult("micFail", "LB || Trade || Place Sukuk Buy order || Android",
                    "Error on Place Sukuk Buy Order: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
