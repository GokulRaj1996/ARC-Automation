package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29422_Validate_Stock_List_Type_In_Submitting_Order extends BaseTest {
    ReportManager ReportManager;

    @Test(priority = 1)
    public void VerifyE2EFunctionality() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_E2E_Functioanlity", scriptname);
            new HomePage(driver).clickOnSettings();
            new SettingsPage(driver).enableShariaCompliantList()
                    .clickOnGotItBtn()
                    .clickOnShariaListSettings();
            new ShariahListSettings(driver).clickOnARCList()
                    .clickOnShariahCheckbox()
                    .clickOnSaveChanges();
            Thread.sleep(3000);
            new ShariahListSettings(driver).clickOnGoToDashboard();
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSaudiTab()
                    .clickTasiTab()
                    .clickOnGeneralList()
                    .selectFirstStock()
                    .clickOnTrade();
            new TradePadSaudiPage(driver).verifyListType("General List")
                    .clickOnbuy()
                    .enterStockQuantity("2")
                    .clickOnBuyBtn()
                    .verifyShariah_errorMessage("The symbol doesn't exist in the ARC List");


            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "View_Stock_List_Type",
                    "Error on View_Stock_List_Type: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
