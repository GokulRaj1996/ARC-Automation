package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29288_IB_Options_CloseThePosition_CoveredShortPutOrder extends BaseTest {

    @Test(description = "")

    public void verify_IBOptions_CloseThePosition_CoveredShortPutOrder() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29291_verify_IBOptions_CloseThePositionCoveredShortPutOrder", scriptName);
            new TradersModePage_SP24(driver)
                    .clickOnSelectedProductsDropDown().selectProducts("International")
                    .Validate_SelectedProducts("International");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).searchAndselect("AAPL")
                    .clickOnExpand().clickOnOptionS_Trade();
            new TradePadInternational(driver).enterStockQuantity1("1")
                    .enterStockPrice("10")
                    .selectStrategy("Cash Covered Short Put")
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .validateSuccessTxt()
                    .clickOnViewActiveOrdersBtn();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Android_ASA_29291_verify_IBOptions_CloseThePositionCoveredShortPutOrder","Error on Android_ASA_29291_verify_IBOptions_CloseThePositionCoveredShortPutOrder"+ e.getMessage());

           e.printStackTrace();
        }
    }
}
