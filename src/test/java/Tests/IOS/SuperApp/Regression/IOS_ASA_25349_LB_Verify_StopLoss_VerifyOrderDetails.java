package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25349_LB_Verify_StopLoss_VerifyOrderDetails extends BaseTest {

    @Test(priority = 1)
    public void LB_Verify_StopLoss_VerifyOrderDetails() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25349_LB_Verify_StopLoss_VerifyOrderDetails", scriptName);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnCancelledTab()
                    .clickOnDeferredTab()
                    .clickOnConditionalTab()
                    .clickOnStopLossTab().validateOrdersExistInTab()
                    .validateStopLossDetails();
            BaseTest.executionStatus = "Success";
            //BackToHome
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25349_LB_Verify_StopLoss_VerifyOrderDetails", "Error on IOS_ASA_25349_LB_Verify_StopLoss_VerifyOrderDetails: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
