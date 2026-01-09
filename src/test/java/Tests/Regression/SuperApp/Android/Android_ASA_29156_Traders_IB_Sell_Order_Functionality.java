package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29156_Traders_IB_Sell_Order_Functionality extends BaseTest {


    ReportManager ReportManager;
    String scriptname = this.getClass().getSimpleName();

    @Test(description = "International Market||To verify Place Sell Market  Functionality || Android")
    public void verifySellOrderFunctionality() {
        try {

            ReportManager = new ReportManager(driver);

            ReportManager.CreateResultFile("Android_ASA_29156_To_validate_functionality_of_Sell", scriptname);

            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("international");
            new Footer(driver).clickOnPorfolios_TradersMode();
            new PortfoliosPage(driver).clickOnHolding()
//                    .clickOnBuyBtn();
                    .clickOnSellBtn();
            new TradePadInternational(driver)
                    .enterStockQuantity("1")
                    .clickOnSellOrderBtn();
//                    .clickOnPlaceOrderBtn()
//                    .clickOnConfirmPlaceOrderBtnIB()
//                    .clickOnViewActiveOrdersBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
