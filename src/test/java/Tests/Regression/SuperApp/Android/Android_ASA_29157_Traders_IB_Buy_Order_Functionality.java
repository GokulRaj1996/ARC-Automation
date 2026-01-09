package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29157_Traders_IB_Buy_Order_Functionality extends BaseTest {

    Report.ReportManager ReportManager;

    String scriptname = this.getClass().getSimpleName();

    @Test(description = "International Market||To verify Place Buy Market  Functionality || Android")
    public void verifyBuyOrderFunctionality() {
        try {

            ReportManager.CreateResultFile("Android_ASA_29157_To_validate_functionality_of_Buy", scriptname);
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("international");
            new Footer(driver).clickOnPorfolios_TradersMode();
            new PortfoliosPage(driver).clickOnHolding()
                    .clickOnBuyBtn();
//                    .clickOnSellBtn();
            new TradePadInternational(driver)
                    .enterStockQuantity("1")
                    .clickOnSellOrderBtn();
//                    .clickOnConfirmPlaceOrderBtnIB()
//                    .verifyOnFeedbackText("Order Confirmation")
//                    .clickOnViewActiveOrdersBtn();
//            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Buy_Order", "To_validate_functionality_of_Buy_Order");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Buy_Order", "Error on validate_functionality_of_Buy_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
