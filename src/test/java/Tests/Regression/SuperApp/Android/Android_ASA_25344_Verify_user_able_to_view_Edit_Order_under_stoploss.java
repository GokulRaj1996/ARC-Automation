package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25344_Verify_user_able_to_view_Edit_Order_under_stoploss extends BaseTest {

    Report.ReportManager ReportManager;
    HomePage homepage;
    OrdersPage orderpage;


    @Test(description = " Verify user is able to view & click on edit, delete & alert option & Edit order functionality -Android")
    public void Saudhi_edit_order() {
        ReportManager = new ReportManager(driver);
        orderpage = new OrdersPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Verify_able_view_click_edit_delete_alert", scriptname);
            new HomePage(driver)
                    .clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .searchAndselect("1020");

            new TradePadSaudiPage(driver).clickOnSell()
                    .enterStockQuantity("1")
                    .Toggle_Market()
                    .clickOrderType()
                    .clickTakeOn()
                    .xyCoordinates()
                    .enterActivationPrice("1")
                    .verifyTakeOn_errorMessage("Invalid Sell Take-Profit value. It must be higher than the current market price and within 200 % below the current market price")
                    .validActivationPrice("10")
                    .clickOnPlaceOrderBtn();

            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnsaudhi_market();
            orderpage.Verify_stoploss_edit_delete();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify_able_view_click_edit_delete_alert", "Verify_able_view_click_edit_delete_alert");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_able_view_click_edit_delete_alert", "Verify_able_view_click_edit_delete_alert is not working /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
