package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29379_Trader_Mode_Verify_Portfolio_details_including_all_investment_screen extends BaseTest {

    @Test(description = "OS_ASA_29379_Trader_Mode_Verify_Portfolio_details")
    public void Trader_Mode_Add_Cash() {
        try {
            ReportManager.CreateResultFile("OS_ASA_29379_Trader_Mode_Verify_Portfolio_details", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .clickOnPorfolios()
                    .selectProductTraderOption("saudi market")
                    .selectProductTraderOption("investment fund")
            .selectProductTraderOption("international")
            .selectProductTraderOption("crowd fund");
            ReportManager.clickSkip();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29164_Trader_Mode_Add_Cash",
                    "Error on IOS_ASA_29164_Trader_Mode_Add_Cash: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
