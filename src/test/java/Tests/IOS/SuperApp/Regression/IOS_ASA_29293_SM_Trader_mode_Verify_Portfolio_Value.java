package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29293_SM_Trader_mode_Verify_Portfolio_Value extends BaseTest {

    @Test(description = "IOS_ASA_29293_SM_Trader_mode_Verify_Portfolio_Value", groups = {"regression"})
    public void comparePortfolioValue() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29293_SM_Trader_mode_Verify_Portfolio_Value", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Saudi Market");
            new Footer(driver).clickOnPorfolios();
            new PortfoliosPage(driver).clickOnTransfer().verifyPortfolioValue().clickOnDone_btn();
            new Footer(driver).clickOnHome();
            new TopBar(driver).checkAndDisableLiteMode();;
            new HomePage(driver)
                    .verifyPortfolioValueNormal();
            new TopBar(driver).checkAndEnableLiteMode();
            new HomePage(driver).comparePortfolioValue_TraderNormal();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29293_SM_Trader_mode_Verify_Portfolio_Value",
                    "Error on IOS_ASA_29293_SM_Trader_mode_Verify_Portfolio_Value: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
