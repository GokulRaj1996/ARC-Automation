package Tests.IOS.SuperApp.Regression;

import Helper.utils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17232_Create_basket_With_Without_Condition_And_Negative_Scenarios extends BaseTest {

    @Test(description = "LB || Basket || Create basket || with same name existing before || IOS View|| ASA_17232")
    public void CreateBasketWithExistingName() throws Exception {

        try {
            ReportManager.CreateResultFile("Create_Basket_with_same_name_existing_before", this.getClass().getSimpleName());

            new Footer(driver).clickOnOrders();
            new TopBar(driver).checkAndSelectProduct("all products");
            new OrdersPage(driver)
                    .clickOnBasketTab()
                    .clickOnCreateBasketBtn()
                    .enterBasketName("   ")
                    .verifyConfirmBasketBtn("disabled")
                    .enterBasketName(utils.generatingRandomStringBounded(4))
                    .clickOnBasketCondition()
                    .selectBasketType(0)
                    .selectBasketOperand(0)
                    .selectBasketCriteria(0)
                    .enterBasketValue(8888)
                    .selectBasketDate()
                    .clickOnBasketConfirm()
                    .verifySuccessMsg("successfully");
                    /*clickOnDoneBtn();
                   .createBasketWithOutCondition("testtest",1)
                    .validateErrorMssg();*/
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB || Basket || Create basket || with same name existing before || IOS View|| ASA_17232"
                    , "Error : LB || Basket || Create basket || with same name existing before || IOS View|| ASA_17232 : /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}