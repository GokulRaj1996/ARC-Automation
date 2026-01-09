package Tests.Android.Sanity;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.TradeInvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16852_IF_Sell_Full extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || Sell || Verify if user is able to do full sell fund - IOS view || ASA-16447")
    public void fullSell() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Android_ASA_16852_IF_Sell_Full", scriptname);
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOnSellBtnIOS();
            new TradeInvestmentFundsPage(driver).clickOnMaxBtn(JsonReaderutils.getValueByKey("Testdata","sellBtn"))
                    .clickOnSellReasonList()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .clickOnDoneBtn();
        }catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Investment Funds || Sell || Verify if user is able to do full sell fund - IOS view || ASA-16447",
                    "Error on Verify Investment Funds || Sell || Verify if user is able to do full sell fund - IOS view || ASA-16447: /n" + e.getMessage());
            e.printStackTrace();
        }
}

}
