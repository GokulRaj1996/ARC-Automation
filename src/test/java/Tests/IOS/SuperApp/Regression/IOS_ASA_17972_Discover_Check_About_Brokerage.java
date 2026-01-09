package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17972_Discover_Check_About_Brokerage extends BaseTest {


    @Test(description= "IOS_ASA_17972_Discover_Check_About_Brokerage",priority = 1, groups = {"regression"})
    public void aboutBrokerage() {

        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17972_Discover_Check_About_Brokerage", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnInternationalTab()
                    .clickOnAboutBrokerage();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17972_Discover_Check_About_Brokerage",
                    "Error on IOS_ASA_17972_Discover_Check_About_Brokerage: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}



