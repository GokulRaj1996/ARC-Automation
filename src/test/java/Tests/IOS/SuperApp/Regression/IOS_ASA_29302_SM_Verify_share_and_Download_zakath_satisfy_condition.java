package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29302_SM_Verify_share_and_Download_zakath_satisfy_condition extends BaseTest {

    @Test(description = "IOS_ASA_29302_Download_zakath_satisfy_condition", groups = {"regression"})
        public void Download_zakath_calculator_PDF() {
            try {
                ReportManager.CreateResultFile("IOS_ASA_29302_Download_zakath_satisfy_condition", this.getClass().getSimpleName());
                new TopBar(driver)
                        .selectProductOption("saudi market");
                new Footer(driver).clickOnDiscover();
                new DiscoverPage(driver)
                        .clickOnSaudiMarketTab()
                        .clickOnSMViewMore()
                        .clickOnZakathCal()
                        .clickOnZakathfeatures("pdf");
                new TopBar(driver).clickOnBackBtn().clickOnBackBtn().clickOnBackBtn();
           /* new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();*/
                BaseTest.executionStatus = "Success";
                new Footer(driver).clickOnHome();
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "IOS_ASA_29302_Download_zakath_satisfy_condition",
                        "Error on IOS_ASA_29302_Download_zakath_satisfy_condition: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }
