package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25493_IB_Portfolio_Amount_Currency extends BaseTest {

    @Test(priority = 1)
    public void portfolioAmountCurrency() throws InterruptedException {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25493_IB_Portfolio_Amount_Currency", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnTradeBtn("Global");
            new TradePadInternational(driver).clickOnStock("1")
                    .verifyOnPortfolioAmount("USD");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25493_IB_Portfolio_Amount_Currency"
                    , "Error on IOS_ASA_25493_IB_Portfolio_Amount_Currency: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
