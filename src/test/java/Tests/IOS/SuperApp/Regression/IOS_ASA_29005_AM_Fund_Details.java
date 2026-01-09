package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29005_AM_Fund_Details extends BaseTest {

    @Test(description = "IOS_ASA_29005_AM_Fund_Details")
    public void verifyFundDetails() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29005_AM_Fund_Details", scriptName);
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver).clickOnInvestmentTab()
                    .clickOnSearchIcon()
                    .clickOnFilterIcon()
                    .selectOrderType("buy")
                    .clickOnSearch()
                    .clickOnOrderAM(0);
            new InvestmentOrderDetailsPage(driver).verifyOnOrderDetails();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29005_AM_Fund_Details",
                    "Error on IOS_ASA_29005_AM_Fund_Details: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
