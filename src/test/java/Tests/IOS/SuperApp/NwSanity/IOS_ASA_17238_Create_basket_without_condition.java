package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17238_Create_basket_without_condition extends BaseTest {

    @Test(description = "LB || Basket || Create basket without condition || name not exist ||IOS View|| ASA_17238")
    public void CreateBasketWithoutCondition() throws Exception {
        try {
            ReportManager.CreateResultFile("Create_basket_without_condition", this.getClass().getSimpleName());

            new Footer(driver).clickOnOrders();
            new TopBar(driver).checkAndSelectProduct("all products");
            new OrdersPage(driver)
                    .clickOnBasketTab()
                    .createBasketWithOutCondition("",0)
                    .validateOnSuccessTxt("Create");
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB || Basket || Create basket without condition || name not exist ||IOS View|| ASA_17238"
                    , "Error : LB || Basket || Create basket without condition || name not exist ||IOS View|| ASA_17238: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}