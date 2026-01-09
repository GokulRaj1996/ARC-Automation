package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ARCD_15844_LB_VerifyFuncOfConditionalOrder_BasedOnCondType_Criteria extends BaseTest {

    @Test(priority = 1)
    public void VerifyFuncOfConditionalOrder_BasedOnCondType_Criteria() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ARCD_15844_LB_VerifyFuncOfConditionalOrder_BasedOnCondType_Criteria", scriptname);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver)
                    .clickOnCancelledTab()
                    .clickOnDeferredTab()
                    .clickOnBasketTab()
                    .clickOnConditionalTab().validateConditionalValues();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ARCD_15844_LB_VerifyFuncOfConditionalOrder_BasedOnCondType_Criteria", "Error on IOS_ARCD_15844_LB_VerifyFuncOfConditionalOrder_BasedOnCondType_Criteria: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
