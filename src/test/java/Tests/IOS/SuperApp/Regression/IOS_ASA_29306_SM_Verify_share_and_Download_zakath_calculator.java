package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29306_SM_Verify_share_and_Download_zakath_calculator extends BaseTest {

    @Test(description = "IOS_ASA_29158_InternationalBrokerageEndtoEnd", groups = {"regression"})
    public void InternationalBrokerageEndtoEnd() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29305_SM_Verify_share_and_Download_zakath_calculator_PDF", this.getClass().getSimpleName());
            new TopBar(driver)
                    .selectProductOption("saudi market");
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSMViewMore()
                    .clickOnZakathCal()
                    .clickOnZakathfeatures("Excel");
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn().clickOnBackBtn();
           /* new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();*/
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29305_SM_Verify_share_and_Download_zakath_calculator_PDF",
                    "Error on IOS_ASA_29305_SM_Verify_share_and_Download_zakath_calculator_PDF: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
