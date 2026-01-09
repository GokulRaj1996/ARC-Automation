package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25491_IB_Trade_Navigate_To_AbuDhabi_Dubai extends BaseTest {

    @Test(description = "IOS_ASA_25491_IB_Trade_Navigate_To_AbuDhabi_Dubai")
    public void navigateToDubai() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25491_IB_Trade_Navigate_To_AbuDhabi_Dubai", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnTradeBtn("Global");
            new TradeInternationalMarketPage(driver)
                    .clickOnNasdaqTab()
                    .clickOnAmexTab()
                    .clickOnDubaiTab()
                    .verifyOnFirstStock()
                    .clickOnABuDhabiTab()
                    .verifyOnFirstStock();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25491_IB_Trade_Navigate_To_AbuDhabi_Dubai",
                    "Error on IOS_ASA_25491_IB_Trade_Navigate_To_AbuDhabi_Dubai: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
