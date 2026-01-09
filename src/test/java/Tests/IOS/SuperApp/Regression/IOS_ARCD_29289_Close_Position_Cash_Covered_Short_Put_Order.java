package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TradePadInternational;
import Pages.Superapp.IOS.TradersModePageIOS_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ARCD_29289_Close_Position_Cash_Covered_Short_Put_Order extends BaseTest{

    @Test(description = "To verify user can close position for Cash covered short put order || IOS")

    public void verify_Close_Position_Cash_Covered_Short_Put_Order() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ARCD_29289_verify_Close_Position_Cash_Covered_Short_Put_Order", scriptName);
            new TradersModePageIOS_SP24(driver)
                    .clickOnSelectedProductsDropDown().selectProducts("International")
                    .Validate_SelectedProducts("International");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).selectFirstStock("AAPL");
            //   .searchAndselect("AAPL")
            // .clickOnOptionS_Trade();
            new TradePadInternational(driver).enterStockQuantityIOS("1")
                    .enterStockPrice("10")
                    .selectStrategy("Cash Covered Short Put")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .validateSuccessTxt()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify IOS_ARCD_29289_verify_Close_Position_Cash_Covered_Short_Put_Order","Error on IOS_ARCD_29289_verify_Close_Position_Cash_Covered_Short_Put_Order"+ e.getMessage());


            e.printStackTrace();
        }
    }

}
