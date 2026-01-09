package Tests.Android.Sanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.Survey;
import Pages.Superapp.Android.TradePadInternational;
import Pages.Superapp.SanityPages.ASA_16386_IB_CancelOrder;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16386_IB_CancelOrder extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16386_IB_CancelOrder verifyIBCancelOrder;

    @Test(priority = 1)
    public void verifyIBCancelOrder() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBCancelOrder = new ASA_16386_IB_CancelOrder(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_CancelOrder", scriptname);

            new Footer(driver)
                    .clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnInternationalTab()
                    .clickOnIBRefreshButton()
                    .ClickOnStock("5252");
            new TradePadInternational(driver)//.clickOnQtyPlusBtn()
                    .enterStockQuantity1("1")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();
            new Survey(driver).closeSurvey();
            new TradePadInternational(driver).clickOnViewActiveOrdersBtn()
                    .clickCancelBtn()
                    .clickOnConfirmBtn()
                    .validateSuccessTxt()
                    .clickOnViewActiveOrdersBtn();
            new Survey(driver).closeSurvey();
            new TradePadInternational(driver).clickCancelBtn()
                    .clickConfirmeBtn()
                    .validateFeedBack("Order canceled successfully");

            // verifyIBCancelOrder.verifyIBCancelOrder();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_CancelOrder",
                    "Error on Verify_IB_CancelOrder: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
