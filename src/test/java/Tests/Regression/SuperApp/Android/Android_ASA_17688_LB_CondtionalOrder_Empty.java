package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_17688_LB_CondtionalOrder_Empty extends BaseTest {

    ReportManager ReportManager;
    HomePage homepage;

    TradePadSaudiPage tradePadSaudiPage;

    @Test(description = "LB || Conditional Order || Create conditional order empty value - Android")
    public void verifyConditionalOrder() {
        try {
            String scriptName=this.getClass().getSimpleName();
            ReportManager = new ReportManager(driver);
            tradePadSaudiPage =new TradePadSaudiPage(driver);
            Report.ReportManager.CreateResultFile("Android_ASA_17688_LB_Conditional Order",scriptName);
            /*Thread.sleep(5000);
            tradePadSaudiPage.clickOnQuickNavigation();
            tradePadSaudiPage.clickOnTradeLocal();
            ReportManager.clickSkip();
          //  tradePadSaudiPage.clickOnSkipBtn();*/
            new Footer(driver).clickOnTradeBtn("Local");
          new MarketsPage(driver).searchAndselect("1010");
          //  tradePadSaudiPage.searchAndClickOnStock("1010");
            tradePadSaudiPage.enterStockQuantity("10");
            tradePadSaudiPage.enterLimitPrice("28");
            tradePadSaudiPage.updateValidity(1);
            tradePadSaudiPage.clickOnOrderType();
            tradePadSaudiPage.clickOnSelectType();
           /* tradePadSaudiPage.clickOnSharePrice();
            tradePadSaudiPage*/


            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }





}
