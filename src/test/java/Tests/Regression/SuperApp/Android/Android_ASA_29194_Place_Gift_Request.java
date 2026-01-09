package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.GiftsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29194_Place_Gift_Request extends BaseTest{

    ReportManager ReportManager;
    GiftsPage giftsPage;
    DiscoverPage discoverPage;
    @Test(description = "|| Verify Placing a gift request|| Android")
    public void verifyGiftsRequest() {
        String scriptname = this.getClass().getSimpleName();
        try {

            ReportManager = new ReportManager(driver);
            discoverPage =new DiscoverPage(driver);
            giftsPage = new GiftsPage(driver);
            ReportManager.CreateResultFile("Android_ASA_29194_To_validate_functionality_of_gift_request", scriptname);
            discoverPage.Click_DiscoverTab();
            discoverPage.clickOnGiftTab();
            giftsPage.clickOnSendGift();
            giftsPage.clickOnEnterMobNumber();
            giftsPage.clickOnProceedBtn();
            giftsPage.clickOnEnterAmount();
            new DiscoverPage(driver).xyCoordinates_IF();
            giftsPage.clickOnEnterDate();
            giftsPage.clickOnMutualFund();
//            giftsPage.clickOnProceedBtn();
            giftsPage.clickOnProceedBtn2();
            giftsPage.clickOngiftMessage();
            giftsPage.clickOnConfirmBtn();
            giftsPage.clickOnConfirmBtn();
            giftsPage.EnterOTP();


            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_gift_request", "To_validate_functionality_of_gift_request");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_gift_request", "Error on validate_functionality_of_gift_request /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
