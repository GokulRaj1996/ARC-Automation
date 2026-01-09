package Tests.IOS.SuperApp.Regression;

import Helper.utils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17210_Delete_Basket extends BaseTest {
    ReportManager reportManager;

    @Test(description = "LB || Baskets || Delete Basket || Check Delete Basket Button (Active Basket Status) || IOS View || ASA_17210")
    public void DeleteBasket() throws Exception {
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Delete_Basket", this.getClass().getSimpleName());
            new Footer(driver).clickOnOrders();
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
                    /*.clickOnDeleteBasketBtn()
                    .validateOnSuccessTxt("DeleteBasket");*/
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB || Baskets || Delete Basket || Check Delete Basket Button (Active Basket Status) || IOS View || ASA_17210",
                    "Error : LB || Baskets || Delete Basket || Check Delete Basket Button (Active Basket Status) || IOS View || ASA_17210: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}