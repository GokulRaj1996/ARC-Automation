package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29382_To_Verify_Flow_of_Adding_Trade_Button extends BaseTest
{
    TradePadSaudiPage TradePadSaudiPage;
    Report.ReportManager ReportManager;
    String scriptname = this.getClass().getSimpleName();
    @Test()
    public void Verify_Adding_Trade_button(){
        TradePadSaudiPage = new TradePadSaudiPage(driver);
        try{
            ReportManager.CreateResultFile("Android_ASA_29382_To_Verify_Flow_of_Adding_Trade_Button", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new PortfoliosPage(driver).clickOnSaudhiPortfolio()
                    .clickOnPortfolio1()
                    .ClickOnTradeBtn();
            TradePadSaudiPage.clickOnSaudiTab();
            new MarketsPage(driver).searchAndselect("1010")
                    .VerifyOnBuyBtn();
            TradePadSaudiPage
                    .enterStockQuantity("1")
                    .enterLimitPrice()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .validateOnOrderConfirmation();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To Verify Flow of Adding Trade Button", "Successfully Verified Flow of Adding Trade Button");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify Flow of Adding Trade Button", "Error on Verify Flow of Adding Trade Button /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
