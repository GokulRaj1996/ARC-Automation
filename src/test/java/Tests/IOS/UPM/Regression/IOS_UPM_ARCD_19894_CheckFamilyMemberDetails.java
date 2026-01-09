package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.FamilyMembersPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class IOS_UPM_ARCD_19894_CheckFamilyMemberDetails extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "IOS_UPM_ARCD_19894_CheckFamilyMemberDetails", priority = 1)
    public void UPM_ARCD_19894_CheckFamilyMemberDetails() {
        upmProduct_flag = true;
        String scriptName = "IOS_UPM_ARCD_19894_CheckFamilyMemberDetails";
        try {
            ReportManager.CreateResultFile("IOS_UPM_ARCD_19894_CheckFamilyMemberDetails", scriptName);

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnFamilyMembers();
            new FamilyMembersPage(driver).validateFamilyMembersDetails();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_ARCD_19894_CheckFamilyMemberDetails", "Error on IOS_UPM_ARCD_19894_CheckFamilyMemberDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

