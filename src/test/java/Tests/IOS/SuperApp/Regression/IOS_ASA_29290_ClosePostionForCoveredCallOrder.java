package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29290_ClosePostionForCoveredCallOrder extends BaseTest {

    @Test(priority = 1)
    public void cancelOrders() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29290_ClosePostionForCoveredCallOrder", scriptname);

            new TopBar(driver).selectProductOption("international");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).selectStock("1").clickOnOptionBtn();
            new OptionsPage(driver).selectFirstStock().clickTradeBtn().selectcash_covered_shortput();
//            new InternationalBrokeragePage(driver).setIncreaseQuantiy().setIncreaseLimitPrice().clickBuyOrder().clickConfirmOrder();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29290_ClosePostionForCoveredCallOrder", "Error on LB_Cancel_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
