package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17528_IB_CancelOrder extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Verify_International_Cancel_Order")
    public void cancel_IB_Order() throws MessagingException, InterruptedException {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17528_Verify_International_Cancel_Order", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver)
                    .clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                    .searchAndselect("AAPL")
                    .clickOnTrade()
                    .enterStockQuantity1("1")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();
           /* new TradePadInternational(driver)
                    .clickOnQtyPlusBtn()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();*/
            //new Survey(driver).closeSurvey();
              new TradePadInternational(driver)
                      .clickOnViewActiveOrdersBtn()
                    .clickCancelBtn()
                    .clickOnConfirmBtn()
                    .validateFeedBack("Order canceled successfully");
              BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_International_Cancel_Order",
                    "Verify_International_Cancel_Order");
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_International_Cancel_Oreder",
                    "Error on Verify_International_Cancel_Oreder: /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
