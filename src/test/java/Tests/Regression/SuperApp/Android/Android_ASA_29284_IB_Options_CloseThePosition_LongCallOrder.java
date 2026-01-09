package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadInternational;
import Pages.Superapp.Android.TradersModePage_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29284_IB_Options_CloseThePosition_LongCallOrder extends BaseTest {

    @Test(description = "")

    public void verify_IBOptions_CloseThePosition_LongCallOrder() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29291_verify_IBOptions_CloseThePositionLongCallOrder", scriptName);
            new TradersModePage_SP24(driver)
                    .clickOnSelectedProductsDropDown().selectProducts("International")
                    .Validate_SelectedProducts("International");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).searchAndselect("AAPL")
                    .clickOnExpand().clickOnOptionS_Trade();
            new TradePadInternational(driver)
                    .enterStockQuantity1("1")
                    .enterStockPrice("10")
                    .selectStrategy("Long Call")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .validateSuccessTxt()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Android_ASA_29291_verify_IBOptions_CloseThePositionLongCallOrder","Error on Android_ASA_29291_verify_IBOptions_CloseThePositionLongCallOrder"+ e.getMessage());

           e.printStackTrace();
        }
    }
}
