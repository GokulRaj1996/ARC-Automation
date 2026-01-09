package Tests.Android.NewSanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.GiftsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29194_Place_Gift_Request extends BaseTest{

    ReportManager ReportManager;
    GiftsPage giftsPage;
    DiscoverPage discoverPage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "|| Verify Placing a gift request|| Android")
    public void verifyGiftsRequest() {
        try {

            ReportManager = new ReportManager(driver);
            discoverPage =new DiscoverPage(driver);
            giftsPage = new GiftsPage(driver);

            ReportManager.CreateResultFile("To_validate_functionality_of_gift_request", scriptname);
            discoverPage.Click_DiscoverTab();
            //  settingsPage.clickOnGotItBtn();
            //  ReportManager.clickSkip();
            discoverPage.clickOnGiftTab();
            giftsPage.clickOnSendGift();
            giftsPage.clickOnEnterMobNumber();
            giftsPage.clickOnProceedBtn();
            giftsPage.clickOnEnterAmount();
            giftsPage.clickOnEnterDate();
            giftsPage.clickOnMutualFund();
            giftsPage.clickOnSaveBtn();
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
