package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class ISO_ASA_29427_Add_Stock_List_Type_In_Stock_Detail extends BaseTest {
    @Test(description = "Verify whether user is able to view Stock details page as per Stock details screen  || IOS")

    public void Add_Stock_List_Type_In_Stock_Detail() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("ISO_ASA_29427_Add_Stock_List_Type_In_Stock_Detail", scriptName);
           new Footer(driver).clickOnMarkets();
           new MarketsPage(driver).clickOnSaudiTab()
                   .clickOnNomucTab()
                   .verifyOnSaudiMarketTab()
                   .clickOnFirstStock()
                   .clickOnSaudiStockDetails("1");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Enable_Unlimited_Investment_Amount","Enable_Unlimited_Investment_Amount"+ e.getMessage());


            e.printStackTrace();
        }
    }
}
