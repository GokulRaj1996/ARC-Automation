package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17064_Shariah_List extends BaseTest {

    @Test(description = "SP 13 || Superapp || To Verify the functionality of shariah list || IOS view")
    public void verifyShariahList() throws InterruptedException {
        try {
            ReportManager.CreateResultFile("verifyShariahList", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnExtrasTab().clickOnShariahList();
            new ShariahList(driver).verifyOnTasiList()
                    .verifyOnNOMUCList()
                    .verifyOnUSAList()
                    .verifyOnGCCMENAList()
                    .verifyOnOtherInternationalList();

            // BackToHOme
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", " verifyShariahList",
                    "Error on verifyShariahList: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
