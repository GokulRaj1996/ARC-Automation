package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17528_IB_CancelOrder extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "IB || Cancel order || Verify Cancel Order || Android View || ASA-17528")
    public void sellInternationalLimitOrder() throws MessagingException, InterruptedException {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_International_Cancel_Oreder", scriptname);
            new Footer(driver)
                    .clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                  //  .ClickOnStock("5252");
                    .searchAndselect("AAPL")
                    .clickOnTrade()
                    //.ClickOnBuy()
                    .enterStockQuantity1("1")
                    //.clickOnMarketPriceTab()
                    //.clickOnQtyPlusBtn()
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
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_International_Cancel_Oreder",
                    "Error on Verify_International_Cancel_Oreder: /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
