package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.BasketPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17204_Check_Delete_Basket_Button extends BaseTest {

    SuperAppLogin superapplogin;
    BasketPage basketPage;
    Report.ReportManager ReportManager;
    @Test(description = "LB || Baskets || Delete Basket || Check Delete Basket Button (Active Basket Status) || Android View")
    public void VerifyBasketFunctionality() {
        superapplogin = new SuperAppLogin(driver);
        basketPage = new BasketPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Basket_Functionality",scriptname);
            basketPage.VerifyBasketFuctionality();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_Basket_Functionality", "Verify_Basket_Functionality is working successfully");
            ReportManager.TestCaseExecutiveSummary();
            //TODO:ASA-17199 TestCases is Clubbed
            writeDatainExcel("Android_ASA_17199_Check_Delete_Basket_Button ","Pass",scriptname);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Basket_Functionality",
                    "Error on Verify_Basket_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
