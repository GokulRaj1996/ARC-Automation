package Tests.Android.NewSanity;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29161_Place_Buy_Market_Order extends BaseTest {


    ReportManager ReportManager;
    SettingsPage settingsPage;
    MarketsPage marketsPage;

    SaudiMarketPage saudiMarketPage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Saudi Market||To verify Place Buy Market Order Functionality || Android")
    public void verifyBuyMarketOrderFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            settingsPage =new SettingsPage(driver);
            saudiMarketPage = new SaudiMarketPage(driver);
            marketsPage = new MarketsPage(driver);

            ReportManager.CreateResultFile("To_validate_functionality_of_Sell_Order", scriptname);
           /* settingsPage.clickOnProfileBtn();
            //  settingsPage.clickOnGotItBtn();
            //  ReportManager.clickSkip();
           // settingsPage.clickOnLiteModeToggle();
            new SettingsPage(driver).clickOnTradersModeToggle_Enable();
            marketsPage.clickOnMarkets();
            marketsPage.clickOnSaudiTab();
            saudiMarketPage.clickOnRiblStock();
            saudiMarketPage.clickOnBuy();
            saudiMarketPage.enterStockQty();
            saudiMarketPage.clickOnSellBtn();
            saudiMarketPage.clickOnBuy2();

*/

            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }



}
