package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ARCD_15839_LB_VerifyFunctionalityOfEditConditionalOrder extends BaseTest {

    @Test(priority = 1)
    public void VerifyFunctionalityOfEditConditionalOrder() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ARCD_15839_LB_VerifyFunctionalityOfEditConditionalOrder", scriptname);
            new Footer(driver).clickOnMarkets();
            new TopBar(driver).selectProductOption("all products");
            new TopBar(driver).selectProductOption("saudimarket");
            new MarketsPage(driver)
                    .searchAndClickOnStock(JsonReaderutils.getValueByKey("IOSData","conditionalBuyStock"))
                    .clickOnBuyStockBtn();
            new TradePadSaudiPage(driver)
                    .enterStockQuantity(JsonReaderutils.getValueByKey("IOSData","buyQty"))
                    .selectOrderType("conditional")
                    .selectConditionType()
                    .selectCondition()
                    .selectCriteria()
                    .enterConditionalValue(25)
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmPlaceOrderBtn()
                    .clickOnViewActiveOrderBtn();
            ReportManager.clickSkip();
            new OrdersPage(driver)
                    .clickOnEditBtn();
            new TradePadSaudiPage(driver)
                    .clickAnyWhere()
                    .selectConditionType()
                    .selectCondition()
                    .selectCriteria()
                    .enterConditionalValue(35)
                    .clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn()
                    .clickOnViewActiveOrderBtn();
            new HomePage(driver).validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            //BackToHome
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ARCD_15839_LB_VerifyFunctionalityOfEditConditionalOrder", "Error on IOS_ARCD_15839_LB_VerifyFunctionalityOfEditConditionalOrder: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
