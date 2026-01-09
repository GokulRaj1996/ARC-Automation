package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28948_To_verify_functionality_Conditional_Order_Create extends BaseTest {

    @Test(priority = 1)
    public void VerifyFuncOfConditionalOrder_BasedOnCondType_Criteria() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_28948_To_verify_functionality_Conditional_Order_Create", scriptname);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new MarketsPage(driver)
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","conditionalBuyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver)
                    .enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .selectOrderType("conditional")
                    .selectConditionType()
                    .selectCondition()
                    .selectCriteria()
                    .enterConditionalValue(4)
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .clickOnViewActiveOrderBtn();
            //ReportManager.clickSkip();
            new OrdersPage(driver)
                    .clickOnEditBtn();
            new TradePadSaudiPage(driver)
                    .clickAnyWhere()
                    .selectConditionType()
                    .selectCondition()
                    .selectCriteria()
                    .enterConditionalValue(3)
                    .clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn()
                    .clickOnViewActiveOrderBtn();
            new HomePage(driver).validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            //BackToHome
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28948_To_verify_functionality_Conditional_Order_Create", "Error on IOS_ARCD_15844_LB_VerifyFuncOfConditionalOrder_BasedOnCondType_Criteria: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
