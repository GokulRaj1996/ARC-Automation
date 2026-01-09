package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29084_Verify_user_select_Portfolios_Upon_Product_selection_DDL extends BaseTest {

    @Test(description = "IOS_ASA_29082_InternationalBrokerageEndtoEnd", groups = {"regression"})
    public void CF_InternalTransfer_IBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29084_Verify_user_select_Portfolios_Upon_Product_selection_DDL", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProductsDM().checkAndSelectProduct("all products")
                    .clickOnProductsDM().checkAndSelectProduct("1")
                    .clickOnProductsDM().checkAndSelectProduct("2")
                    .clickOnProductsDM().checkAndSelectProduct("3")
                    .clickOnProductsDM().checkAndSelectProduct("4")
                    .clickOnProductsDM().checkAndSelectProduct("1");
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29084_Verify_user_select_Portfolios_Upon_Product_selection_DDL",
                    "Error on IOS_ASA_29084_Verify_user_select_Portfolios_Upon_Product_selection_DDL: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
