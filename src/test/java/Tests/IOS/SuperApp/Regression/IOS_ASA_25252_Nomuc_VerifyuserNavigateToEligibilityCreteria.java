package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25252_Nomuc_VerifyuserNavigateToEligibilityCreteria extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_25252_Nomuc_VerifyuserNavigateToEligibilityCreteria", groups = {"regression"})
    public void Nomuc_VerifyuserNavigateToEligibilityCreteria() {
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_25252_Nomuc_VerifyuserNavigateToEligibilityCreteria", this.getClass().getSimpleName());
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).checkAndSelectProduct("all products");
            new MarketsPage(driver).clickOnSaudiTab().clickOnNomucTab().selectStock("1")
                    .clickOnTradeBtn("LB");
            new TradeSaudiMarketPage(driver)
                    .ValidateNomucSubscriptionMssg()
                    .clickOnSubscribe()
                    .validateScrTitleTXT("NOMUC Subscription");
            BaseTest.executionStatus = "Success";
            //BackToHOme
            new TopBar(driver).clickOnBackBtn();
            new TradeSaudiMarketPage(driver).clickOnCancel();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25252_Nomuc_VerifyuserNavigateToEligibilityCreteria",
                    "Error on IOS_ASA_25252_Nomuc_VerifyuserNavigateToEligibilityCreteria: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
