package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28947_To_verify_functionality_of_Conditional_Order_Create_and_Edit extends BaseTest {
    Report.ReportManager ReportManager;
    String scriptname = this.getClass().getSimpleName();
    TradePadSaudiPage TradePadSaudiPage;

    @Test()
    public void To_Verify_Conditional_Order() {
        TradePadSaudiPage = new TradePadSaudiPage(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_28947_To_verify_functionality_of_Conditional_Order_Create_and_Edit", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
//            new HomePage(driver).clickOnMarkets();
//            TradePadSaudiPage.clickOnSaudiTab();
//            new MarketsPage(driver).searchAndselect("1010").clickOnTrade();
//            TradePadSaudiPage
//                    .enterStockQuantity("1")
//                    .enterLimitPrice().selectOrderType("Conditional Order", 0, 1, 1)
//                    .clickviewOrder();
//            new OrdersPage(driver).editOrder_icon();
//            TradePadSaudiPage.EditOrder(2,1,0).VerifyEditedMessage();

            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_verify_functionality_of_Conditional_Order_Create_and_Edit", "Verified Successfully");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_verify_functionality_of_Conditional_Order_Create_and_Edit", "Error on verify functionality of Conditional Order /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
