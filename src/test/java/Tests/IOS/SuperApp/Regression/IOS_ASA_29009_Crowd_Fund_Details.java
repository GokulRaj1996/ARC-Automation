package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29009_Crowd_Fund_Details extends BaseTest {

    @Test(description = "IOS_ASA_29009_Crowd_Fund_Details")
    public void verifyFundDetails() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29009_Crowd_Fund_Details", scriptName);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("crowd fund");
            new MarketsPage(driver)
                    .clickOnCrowdFundProduct(0);
            new CrowdFundPage(driver)
                    .verifyOnFundDetails()
                    .verifyOnCalculations()
                    .verifyIncreaseExpectedAmount()
                    .verifyDecreaseExpectedAmount()
                    .verifyIncreaseInvestingAmount()
                    .verifyDecreaseInvestingAmount()
                    .verifyPayAmount();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29009_Crowd_Fund_Details",
                    "Error on IOS_ASA_29009_Crowd_Fund_Details: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
