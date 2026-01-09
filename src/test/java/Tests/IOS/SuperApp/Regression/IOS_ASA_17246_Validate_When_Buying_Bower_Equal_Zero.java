package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradePadSaudiPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17246_Validate_When_Buying_Bower_Equal_Zero extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_17246_Validate_When_Buying_Bower_Equal_Zero")
    public void BuyMarketOrder() throws InterruptedException {
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17246_Validate_When_Buying_Bower_Equal_Zero", this.getClass().getSimpleName());
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver).clickOnSaudiTab()
                    .selectSIBCStock()
                    .clickOnBuyBtn();
            new TradePadSaudiPage(driver)
                    .enterStockQuantityLB("100")
                    .clickOnPlaceOrderBtn()
                    .validateWarningMssgNoCash()
                    .clickOnAdjustAmountBtn();
            BaseTest.executionStatus = "Success";

            //BackToHome
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();

            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Validate_When_Buying_Bower_Equal_Zero",
                    "Error on Validate_When_Buying_Bower_Equal_Zero: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
